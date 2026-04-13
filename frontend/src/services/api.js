import axios from 'axios';

const API = 'http://localhost:8080/api';

// Student Auth
export const studentRegister = async (name, email, password) => {
    const response = await axios.post(`${API}/students/register`, { name, email, password });
    return response.data;
};

export const studentLogin = async (email, password) => {
    const response = await axios.post(`${API}/students/login`, { email, password });
    return response.data;
};

// Admin Auth
export const adminLogin = async (username, password) => {
    const response = await axios.post(`${API}/admin/login`, { username, password });
    return response.data;
};

// Events
export const getAllEvents = async () => {
    const response = await axios.get(`${API}/events`);
    return response.data;
};

export const createEvent = async (eventData) => {
    const response = await axios.post(`${API}/events`, eventData);
    return response.data;
};

export const deleteEvent = async (id) => {
    const response = await axios.delete(`${API}/events/${id}`);
    return response.data;
};

export const getEventParticipants = async (eventId) => {
    const response = await axios.get(`${API}/events/${eventId}/participants`);
    return response.data;
};

export const getEventById = async (id) => {
    const response = await axios.get(`${API}/events/${id}`);
    return response.data;
};

// Registrations
export const registerForEvent = async (studentId, eventId) => {
    const response = await axios.post(`${API}/registrations/register`, { studentId, eventId });
    return response.data;
};

export const getStudentEvents = async (studentId) => {
    const response = await axios.get(`${API}/registrations/student/${studentId}/events`);
    return response.data;
};

// Certificate
export const getRegistrationId = async (studentId, eventId) => {
    const response = await axios.get(`${API}/certificate/get-registration-id`, {
        params: { studentId, eventId }
    });
    return response.data;
};

export const downloadCertificate = async (registrationId) => {
    const response = await axios.get(`${API}/certificate/generate/${registrationId}`, {
        responseType: 'blob'
    });
    return response;
};