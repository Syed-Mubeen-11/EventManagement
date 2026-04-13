import { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import toast from 'react-hot-toast';
import { getStudentEvents, getRegistrationId, downloadCertificate } from '../services/api';

function MyRegistrations() {
    const [events, setEvents] = useState([]);
    const [downloading, setDownloading] = useState({});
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
            const data = await getStudentEvents(studentId);
            setEvents(data);
        } catch (error) {
            toast.error('Failed to load your events');
        }
    };

    const handleDownloadCertificate = async (eventId, eventTitle) => {
        setDownloading(prev => ({ ...prev, [eventId]: true }));
        
        try {
            // Step 1: Get registration ID
            const regData = await getRegistrationId(studentId, eventId);
            
            if (!regData.registrationId) {
                toast.error('Registration not found');
                return;
            }
            
            // Step 2: Download certificate
            const response = await downloadCertificate(regData.registrationId);
            
            // Step 3: Create download link
            const url = window.URL.createObjectURL(new Blob([response.data]));
            const link = document.createElement('a');
            link.href = url;
            link.setAttribute('download', `Certificate_${studentName}_${eventTitle}.pdf`);
            document.body.appendChild(link);
            link.click();
            link.remove();
            window.URL.revokeObjectURL(url);
            
            toast.success('Certificate downloaded!');
            
        } catch (error) {
            console.error('Error:', error);
            toast.error(error.response?.data?.error || 'Failed to download certificate');
        } finally {
            setDownloading(prev => ({ ...prev, [eventId]: false }));
        }
    };

    const handleLogout = () => {
        localStorage.removeItem('studentId');
        localStorage.removeItem('studentName');
        localStorage.removeItem('studentEmail');
        toast.success('Logged out');
        navigate('/student/login');
    };

    if (events.length === 0) {
        return (
            <div className="container mx-auto px-4 py-16 text-center">
                <div className="flex justify-end mb-4">
                    <button
                        onClick={handleLogout}
                        className="bg-red-600 text-white px-4 py-2 rounded hover:bg-red-700"
                    >
                        Logout
                    </button>
                </div>
                <h1 className="text-3xl font-bold text-gray-800 mb-4">My Registered Events</h1>
                <div className="bg-white rounded-lg shadow-md p-8 max-w-md mx-auto">
                    <p className="text-gray-600 mb-4">You haven't registered for any events yet.</p>
                    <button
                        onClick={() => navigate('/student/events')}
                        className="bg-blue-600 text-white px-4 py-2 rounded hover:bg-blue-700"
                    >
                        Browse Events
                    </button>
                </div>
            </div>
        );
    }

    return (
        <div className="container mx-auto px-4 py-8">
            <div className="flex justify-between items-center mb-6">
                <h1 className="text-3xl font-bold text-gray-800">My Registered Events</h1>
                <div className="flex gap-3">
                    <button
                        onClick={() => navigate('/student/events')}
                        className="bg-blue-600 text-white px-4 py-2 rounded hover:bg-blue-700 transition"
                    >
                        ← Browse Events
                    </button>
                    <button
                        onClick={handleLogout}
                        className="bg-red-600 text-white px-4 py-2 rounded hover:bg-red-700 transition"
                    >
                        Logout
                    </button>
                </div>
            </div>

            <div className="bg-green-100 border-l-4 border-green-600 p-4 mb-6 rounded">
                <p className="text-gray-700">
                    Welcome back, <strong>{studentName}</strong>! You have registered for <strong>{events.length}</strong> event(s).
                </p>
                <p className="text-gray-600 text-sm mt-1">
                    📜 Click "Download Certificate" to get your participation certificate.
                </p>
            </div>

            <div className="grid md:grid-cols-2 lg:grid-cols-3 gap-6">
                {events.map((event) => (
                    <div key={event.id} className="bg-white rounded-lg shadow-md overflow-hidden hover:shadow-lg transition">
                        <div className="p-6">
                            <div className="flex justify-between items-start mb-3">
                                <h3 className="text-xl font-bold text-gray-800">{event.title}</h3>
                                <span className="bg-green-100 text-green-700 text-xs px-2 py-1 rounded-full">
                                    {event.status}
                                </span>
                            </div>
                            
                            <div className="space-y-2 mb-4">
                                <p className="text-gray-600 flex items-center">
                                    <span className="mr-2">📅</span> {event.date}
                                </p>
                                <p className="text-gray-600 flex items-center">
                                    <span className="mr-2">📍</span> {event.venue}
                                </p>
                                <p className="text-gray-600 text-sm mt-2">
                                    {event.description}
                                </p>
                            </div>
                            
                            <div className="flex gap-2 mt-4 pt-3 border-t">
                                <button
                                    onClick={() => handleDownloadCertificate(event.id, event.title)}
                                    disabled={downloading[event.id]}
                                    className="w-full bg-purple-600 text-white px-4 py-2 rounded hover:bg-purple-700 transition text-sm flex items-center justify-center gap-2 disabled:opacity-50"
                                >
                                    {downloading[event.id] ? (
                                        '⏳ Generating...'
                                    ) : (
                                        '📜 Download Certificate'
                                    )}
                                </button>
                            </div>
                        </div>
                    </div>
                ))}
            </div>
        </div>
    );
}

export default MyRegistrations;