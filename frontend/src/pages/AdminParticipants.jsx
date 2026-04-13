import { useState, useEffect } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import toast from 'react-hot-toast';
import { getEventParticipants, getEventById } from '../services/api';

function AdminParticipants() {
    const { eventId } = useParams();
    const [participants, setParticipants] = useState([]);
    const [event, setEvent] = useState(null);
    const navigate = useNavigate();

    useEffect(() => {
        loadData();
    }, []);

    const loadData = async () => {
        try {
            const [participantsData, eventData] = await Promise.all([
                getEventParticipants(eventId),
                getEventById(eventId)
            ]);
            setParticipants(participantsData);
            setEvent(eventData);
        } catch (error) {
            toast.error('Failed to load data');
        }
    };

    return (
        <div className="container mx-auto px-4 py-8">
            <button onClick={() => navigate('/admin/events')} className="text-blue-600 mb-4 inline-block">← Back</button>
            <h1 className="text-3xl font-bold mb-2">{event?.title} - Participants</h1>
            <p className="text-gray-600 mb-6">Total: {participants.length} registered</p>

            <div className="bg-white rounded-lg shadow-md overflow-hidden">
                <table className="w-full">
                    <thead className="bg-gray-800 text-white">
                        <tr><th className="p-3">#</th><th>Name</th><th>Email</th><th>Registered At</th></tr>
                    </thead>
                    <tbody>
                        {participants.map((p, i) => (
                            <tr key={i} className="border-b">
                                <td className="p-3">{i+1}</td>
                                <td className="p-3">{p.studentName}</td>
                                <td className="p-3">{p.studentEmail}</td>
                                <td className="p-3">{p.registeredAt}</td>
                            </tr>
                        ))}
                    </tbody>
                </table>
                {participants.length === 0 && <div className="text-center p-8 text-gray-500">No participants yet</div>}
            </div>
        </div>
    );
}

export default AdminParticipants;