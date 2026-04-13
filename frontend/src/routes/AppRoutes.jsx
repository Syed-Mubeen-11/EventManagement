import { Routes, Route } from 'react-router-dom';
import HomePage from '../pages/HomePage';
import AdminLogin from '../pages/AdminLogin';
import AdminEvents from '../pages/AdminEvents';
import AdminParticipants from '../pages/AdminParticipants';
import StudentLogin from '../pages/StudentLogin';
import StudentRegister from '../pages/StudentRegister';
import StudentEvents from '../pages/StudentEvents';
import MyRegistrations from '../pages/MyRegistrations';
import { AdminRoute, StudentRoute } from '../components/ProtectedRoute';

function AppRoutes() {
    return (
        <Routes>
            {/* Public Routes */}
            <Route path="/" element={<HomePage />} />
            <Route path="/admin/login" element={<AdminLogin />} />
            <Route path="/student/login" element={<StudentLogin />} />
            <Route path="/student/register" element={<StudentRegister />} />

            {/* Admin Protected Routes */}
            <Route path="/admin/events" element={
                <AdminRoute>
                    <AdminEvents />
                </AdminRoute>
            } />
            <Route path="/admin/participants/:eventId" element={
                <AdminRoute>
                    <AdminParticipants />
                </AdminRoute>
            } />

            {/* Student Protected Routes */}
            <Route path="/student/events" element={
                <StudentRoute>
                    <StudentEvents />
                </StudentRoute>
            } />
            <Route path="/student/my-events" element={
                <StudentRoute>
                    <MyRegistrations />
                </StudentRoute>
            } />
        </Routes>
    );
}

export default AppRoutes;