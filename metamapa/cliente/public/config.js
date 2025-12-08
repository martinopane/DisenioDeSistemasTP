// Valores para trabajar en tu máquina local
window.config = {
    API_URL: "http://localhost:8080",
    ADMIN_API_URL: "http://localhost:8081",
    OAUTH_ISSUER: "http://localhost:8080/realms/metamapa",
    OAUTH_CLIENT_ID: "metamapa-frontend",
    OAUTH_SCOPE: "openid profile email",
    OAUTH_REDIRECT_URI: "http://localhost:5173/callback",

    // --- NUEVA CONFIGURACIÓN DE MAPA ---
    MAP_DEFAULT_LAT: -34.6037, // Coordenada por defecto (ej: Buenos Aires)
    MAP_DEFAULT_LON: -58.3816,
    MAP_DEFAULT_ZOOM: 12,
    MAP_TILE_LAYER: "https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png",
    MAP_ATTRIBUTION: "&copy; OpenStreetMap contributors"
};