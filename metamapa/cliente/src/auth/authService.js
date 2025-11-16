import { UserManager, WebStorageStateStore } from 'oidc-client-ts';

const cfg = window.__RUNTIME_CONFIG__ || {};
const settings = {
    authority: cfg.issuer,
    client_id: cfg.clientId,
    redirect_uri: cfg.redirectUri,
    post_logout_redirect_uri: cfg.postLogoutRedirectUri,
    response_type: 'code',            // Authorization Code -> PKCE S256 por defecto
    scope: 'openid profile email',
    loadUserInfo: true,
    automaticSilentRenew: false,
    userStore: new WebStorageStateStore({ store: window.localStorage }),
    // oidc-client-ts usa PKCE S256 por defecto cuando response_type = 'code'
};

const mgr = new UserManager(settings);

// Inicia login (redirige a Keycloak con PKCE S256)
export function login() {
    return mgr.signinRedirect();
}

// Maneja callback tras redirección desde Keycloak
export async function handleCallback() {
    // return mgr.signinRedirectCallback(); // intercambia código por tokens
    const user = await mgr.signinRedirectCallback();
    return user;
}

// Cierra sesión
export function logout() {
    return mgr.signoutRedirect();
}

// Obtener usuario actual (si ya autenticado)
export function getUser() {
    return mgr.getUser();
}

mgr.events.addUserLoaded(u => console.info("user loaded", u));
mgr.events.addUserSignedOut(() => console.info("user signed out"));

// Escuchar cambios (opcional)
mgr.events.addUserLoaded(u => {
    console.info('user loaded', u);
});
mgr.events.addUserSignedOut(() => {
    console.info('user signed out');
});

export { mgr };