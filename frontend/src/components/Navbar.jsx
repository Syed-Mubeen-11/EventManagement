import { Link, useNavigate } from 'react-router-dom';
import toast from 'react-hot-toast';

function Navbar() {
    const navigate = useNavigate();
    const isAdmin = localStorage.getItem('isAdmin');
    const studentName = localStorage.getItem('studentName');

    const handleAdminLogout = () => {
        localStorage.removeItem('isAdmin');
        localStorage.removeItem('adminUsername');
        toast.success('Admin logged out');
        navigate('/');
    };

    const handleStudentLogout = () => {
        localStorage.removeItem('studentId');
        localStorage.removeItem('studentName');
        localStorage.removeItem('studentEmail');
        toast.success('Student logged out');
        navigate('/');
    };

    return (
        <nav className="bg-blue-600 text-white shadow-lg">
            <div className="container mx-auto px-4">
                <div className="flex justify-between items-center py-4">
                    <Link to="/" className="text-2xl font-bold">
                        🎓 EventHub
                    </Link>
                    
                    <div className="flex space-x-4 items-center">
                        {/* Admin Section */}
                        {isAdmin ? (
                            <>
                                <span className="text-sm">👨‍💼 {localStorage.getItem('adminUsername')}</span>
                                <button 
                                    onClick={handleAdminLogout} 
                                    className="bg-red-500 px-3 py-1 rounded hover:bg-red-600 transition"
                                >
                                    Logout
                                </button>
                            </>
                        ) : (
                            <Link to="/admin/login" className="px-3 py-1 rounded hover:bg-blue-700 transition">
                                Admin Login
                            </Link>
                        )}
                        
                        {/* Student Section */}
                        {studentName ? (
                            <>
                                <span className="text-sm">👋 {studentName}</span>
                                <Link to="/student/events" className="px-3 py-1 rounded hover:bg-blue-700 transition">
                                    Events
                                </Link>
                                <Link to="/student/my-events" className="px-3 py-1 rounded hover:bg-blue-700 transition">
                                    My Events
                                </Link>
                                <button 
                                    onClick={handleStudentLogout} 
                                    className="bg-red-500 px-3 py-1 rounded hover:bg-red-600 transition"
                                >
                                    Logout
                                </button>
                            </>
                        ) : (
                            <Link to="/student/login" className="px-3 py-1 rounded hover:bg-blue-700 transition">
                                Student Login
                            </Link>
                        )}
                    </div>
                </div>
            </div>
        </nav>
    );
}

export default Navbar;