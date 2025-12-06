import { UserManager, WebStorageStateStore } from 'oidc-client-ts';

// 1. Obtener configuración o valores por defecto (seguridad ante fallos)
const config = window.config || {};
const authority = config.OAUTH_ISSUER || "http://localhost:8080/realms/metamapa";
const clientId = config.OAUTH_CLIENT_ID || "metamapa-frontend";
const scope = config.OAUTH_SCOPE || "openid profile email";

// 2. Configuración de OIDC
const settings = {
    authority: authority,
    client_id: clientId,
    redirect_uri: window.location.origin + "/callback",
    post_logout_redirect_uri: window.location.origin + "/",
    response_type: 'code',
    scope: scope,
    userStore: new WebStorageStateStore({ store: window.localStorage }),
    automaticSilentRenew: true,
};

// 3. Inicializar Manager
export const mgr = new UserManager(settings);

// 4. Funciones exportadas (API limpia)
export async function login() { return mgr.signinRedirect(); }
export async function logout() { return mgr.signoutRedirect(); }
export async function handleCallback() { return mgr.signinRedirectCallback(); }
export async function getUser() { return mgr.getUser(); }
export async function isLoggedIn() {
    const user = await mgr.getUser();
    return !!(user && !user.expired);
}
export async function getToken() {
    const user = await mgr.getUser();
    return user ? user.access_token : null;
}
export async function updateToken() { return mgr.getUser(); }
export async function hasResourceRole(role) {
    const user = await mgr.getUser();
    // Ajuste para Keycloak estándar
    if (user && user.profile && user.profile.realm_access && user.profile.realm_access.roles) {
        return user.profile.realm_access.roles.includes(role);
    }
    return false;
}

export default { mgr, login, logout, handleCallback, getUser, isLoggedIn, getToken, updateToken, hasResourceRole };