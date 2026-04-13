import { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import toast from 'react-hot-toast';
import { getAllEvents, createEvent, deleteEvent } from '../services/api';
import EventCard from '../components/EventCard';

function AdminEvents() {
    const [events, setEvents] = useState([]);
    const [showForm, setShowForm] = useState(false);
    const [formData, setFormData] = useState({
        title: '',
        date: '',
        venue: '',
        description: ''
    });
    const navigate = useNavigate();

    useEffect(() => {
        const isAdmin = localStorage.getItem('isAdmin');
        if (!isAdmin) {
            navigate('/admin/login');
            return;
        }
        loadEvents();
    }, []);

    const loadEvents = async () => {
        try {
            const data = await getAllEvents();
            setEvents(data);
        } catch (error) {
            toast.error('Failed to load events');
        }
    };

    const handleSubmit = async (e) => {
        e.preventDefault();
        try {
            await createEvent(formData);
            toast.success('Event created successfully!');
            setShowForm(false);
            setFormData({ title: '', date: '', venue: '', description: '' });
            loadEvents();
        } catch (error) {
            toast.error('Failed to create event');
        }
    };

    const handleDelete = async (id) => {
        if (window.confirm('Are you sure you want to delete this event?')) {
            try {
                await deleteEvent(id);
                toast.success('Event deleted successfully');
                loadEvents();
            } catch (error) {
                toast.error('Failed to delete event');
            }
        }
    };

    const handleLogout = () => {
        localStorage.removeItem('isAdmin');
        localStorage.removeItem('adminUsername');
        toast.success('Admin logged out');
        navigate('/');
    };

    return (
        <div className="container mx-auto px-4 py-8">
            <div className="flex justify-between items-center mb-6">
                <h1 className="text-3xl font-bold text-gray-800">Manage Events</h1>
                <div className="flex gap-3">
                    <button
                        onClick={() => setShowForm(!showForm)}
                        className="bg-blue-600 text-white px-4 py-2 rounded hover:bg-blue-700 transition"
                    >
                        {showForm ? 'Cancel' : '+ Create Event'}
                    </button>
                    <button
                        onClick={handleLogout}
                        className="bg-red-600 text-white px-4 py-2 rounded hover:bg-red-700 transition"
                    >
                        Logout
                    </button>
                </div>
            </div>

            {showForm && (
                <div className="bg-white rounded-lg shadow-md p-6 mb-8">
                    <h2 className="text-xl font-bold mb-4">Create New Event</h2>
                    <form onSubmit={handleSubmit}>
                        <div className="grid md:grid-cols-2 gap-4">
                            <input
                                type="text"
                                placeholder="Event Title"
                                className="border border-gray-300 p-2 rounded focus:outline-none focus:ring-2 focus:ring-blue-600"
                                value={formData.title}
                                onChange={(e) => setFormData({ ...formData, title: e.target.value })}
                                required
                            />
                            <input
                                type="date"
                                className="border border-gray-300 p-2 rounded focus:outline-none focus:ring-2 focus:ring-blue-600"
                                value={formData.date}
                                onChange={(e) => setFormData({ ...formData, date: e.target.value })}
                                required
                            />
                            <input
                                type="text"
                                placeholder="Venue"
                                className="border border-gray-300 p-2 rounded focus:outline-none focus:ring-2 focus:ring-blue-600"
                                value={formData.venue}
                                onChange={(e) => setFormData({ ...formData, venue: e.target.value })}
                                required
                            />
                            <textarea
                                placeholder="Description"
                                className="border border-gray-300 p-2 rounded md:col-span-2 focus:outline-none focus:ring-2 focus:ring-blue-600"
                                rows="3"
                                value={formData.description}
                                onChange={(e) => setFormData({ ...formData, description: e.target.value })}
                                required
                            />
                        </div>
                        <button
                            type="submit"
                            className="mt-4 bg-green-600 text-white px-6 py-2 rounded hover:bg-green-700 transition"
                        >
                            Create Event
                        </button>
                    </form>
                </div>
            )}

            <div className="grid md:grid-cols-2 lg:grid-cols-3 gap-6">
                {events.map((event) => (
                    <div key={event.id} className="relative">
                        <EventCard
                            event={event}
                            isStudent={false}
                            showParticipantCount={true}
                        />
                        <div className="flex gap-2 mt-3">
                            <button
                                onClick={() => navigate(`/admin/participants/${event.id}`)}
                                className="flex-1 bg-blue-600 text-white px-3 py-2 rounded hover:bg-blue-700 transition text-sm"
                            >
                                View Participants ({event.participantCount || 0})
                            </button>
                            <button
                                onClick={() => handleDelete(event.id)}
                                className="bg-red-600 text-white px-3 py-2 rounded hover:bg-red-700 transition text-sm"
                            >
                                Delete
                            </button>
                        </div>
                    </div>
                ))}
            </div>

            {events.length === 0 && (
                <div className="text-center py-12">
                    <p className="text-gray-500">No events created yet. Click "Create Event" to get started.</p>
                </div>
            )}
        </div>
    );
}

export default AdminEvents;