import { Navigate } from 'react-router-dom';

export const AdminRoute = ({ children }) => {
    const isAdmin = localStorage.getItem('isAdmin');
    return isAdmin ? children : <Navigate to="/admin/login" />;
};

export const StudentRoute = ({ children }) => {
    const studentId = localStorage.getItem('studentId');
    return studentId ? children : <Navigate to="/student/login" />;
};