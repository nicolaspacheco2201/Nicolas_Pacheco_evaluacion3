// Detectar si estamos en Docker o en Live Server
const API_URL =
    (window.API_URL) ||
    (location.hostname !== "localhost"
        ? "http://backend:8080"
        : "http://localhost:8080");

window.API_URL = API_URL;