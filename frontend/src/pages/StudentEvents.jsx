import { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import toast from 'react-hot-toast';
import { getAllEvents, registerForEvent } from '../services/api';
import EventCard from '../components/EventCard';

function StudentEvents() {
    const [events, setEvents] = useState([]);
    const navigate = useNavigate();
    const studentId = localStorage.getItem('studentId');
    const studentName = localStorage.getItem('studentName');

    useEffect(() => {
        if (!studentId) {
            navigate('/student/login');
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

    const handleRegister = async (eventId) => {
        try {
            const result = await registerForEvent(studentId, eventId);
            toast.success(result);
            loadEvents();
        } catch (error) {
            toast.error(error.response?.data || 'Registration failed');
        }
    };

    const handleLogout = () => {
        localStorage.removeItem('studentId');
        localStorage.removeItem('studentName');
        localStorage.removeItem('studentEmail');
        toast.success('Logged out');
        navigate('/student/login');
    };

    return (
        <div className="container mx-auto px-4 py-8">
            <div className="flex justify-between items-center mb-6">
                <h1 className="text-3xl font-bold text-gray-800">Available Events</h1>
                <div className="flex gap-3">
                    <button
                        onClick={() => navigate('/student/my-events')}
                        className="bg-green-600 text-white px-4 py-2 rounded hover:bg-green-700 transition"
                    >
                        My Events →
                    </button>
                    <button
                        onClick={handleLogout}
                        className="bg-red-600 text-white px-4 py-2 rounded hover:bg-red-700 transition"
                    >
                        Logout
                    </button>
                </div>
            </div>

            <div className="bg-blue-100 border-l-4 border-blue-600 p-4 mb-6 rounded">
                <p className="text-gray-700">Welcome, <strong>{studentName}</strong>! Register for events below.</p>
            </div>

            <div className="grid md:grid-cols-2 lg:grid-cols-3 gap-6">
                {events.map((event) => (
                    <EventCard
                        key={event.id}
                        event={event}
                        isStudent={true}
                        onRegister={handleRegister}
                        showParticipantCount={true}
                    />
                ))}
            </div>

            {events.length === 0 && (
                <div className="text-center py-12">
                    <p className="text-gray-500">No events available at the moment.</p>
                </div>
            )}
        </div>
    );
}

export default StudentEvents;