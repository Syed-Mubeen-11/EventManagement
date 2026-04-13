import { Link } from 'react-router-dom';

function HomePage() {
    return (
        <div className="container mx-auto px-4 py-16">
            <div className="text-center mb-12">
                <h1 className="text-5xl font-bold text-gray-800 mb-4">
                    Smart College Event Management
                </h1>
                <p className="text-xl text-gray-600">
                    Manage and discover college events easily
                </p>
            </div>

            <div className="grid md:grid-cols-2 gap-8 max-w-4xl mx-auto">
                <Link to="/admin/login" className="bg-white rounded-xl shadow-lg p-8 text-center hover:shadow-2xl transition transform hover:-translate-y-1">
                    <div className="text-6xl mb-4">👨‍💼</div>
                    <h2 className="text-2xl font-bold text-gray-800 mb-2">Admin Portal</h2>
                    <p className="text-gray-600">Create events and manage participants</p>
                </Link>

                <Link to="/student/login" className="bg-white rounded-xl shadow-lg p-8 text-center hover:shadow-2xl transition transform hover:-translate-y-1">
                    <div className="text-6xl mb-4">👨‍🎓</div>
                    <h2 className="text-2xl font-bold text-gray-800 mb-2">Student Portal</h2>
                    <p className="text-gray-600">Register for events and track participation</p>
                </Link>
            </div>
        </div>
    );
}

export default HomePage;