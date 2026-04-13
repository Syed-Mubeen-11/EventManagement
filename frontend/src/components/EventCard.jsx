function EventCard({ event, onRegister, isStudent, showParticipantCount = true }) {
    return (
        <div className="bg-white rounded-lg shadow-md overflow-hidden hover:shadow-lg transition-shadow">
            <div className="p-6">
                <div className="flex justify-between items-start mb-3">
                    <h3 className="text-xl font-bold text-gray-800">{event.title}</h3>
                    {event.status === 'UPCOMING' ? (
                        <span className="bg-green-100 text-green-700 text-xs px-2 py-1 rounded-full">Upcoming</span>
                    ) : (
                        <span className="bg-red-100 text-red-700 text-xs px-2 py-1 rounded-full">Closed</span>
                    )}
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
                
                <div className="flex justify-between items-center mt-4 pt-3 border-t">
                    {showParticipantCount && (
                        <span className="text-sm text-gray-500">
                            👥 {event.participantCount || 0} registered
                        </span>
                    )}
                    
                    {isStudent && event.status === 'UPCOMING' && (
                        <button
                            onClick={() => onRegister(event.id)}
                            className="bg-blue-600 text-white px-4 py-2 rounded-lg hover:bg-blue-700 transition"
                        >
                            Register Now
                        </button>
                    )}
                    
                    {isStudent && event.status === 'CLOSED' && (
                        <span className="text-gray-400 text-sm">Registration Closed</span>
                    )}
                </div>
            </div>
        </div>
    );
}

export default EventCard;