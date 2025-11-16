--
-- PostgreSQL database dump
--

\restrict oRaWO6J4LN91ZnPjGBzRkSKN1JSTI9OBBylk6SgdpNctmdUOc0BtHNZOfEGfojD

-- Dumped from database version 15.15 (Debian 15.15-1.pgdg13+1)
-- Dumped by pg_dump version 15.15 (Debian 15.15-1.pgdg13+1)

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

SET default_tablespace = '';

SET default_table_access_method = heap;

--
-- Name: admin_event_entity; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.admin_event_entity (
    id character varying(36) NOT NULL,
    admin_event_time bigint,
    realm_id character varying(255),
    operation_type character varying(255),
    auth_realm_id character varying(255),
    auth_client_id character varying(255),
    auth_user_id character varying(255),
    ip_address character varying(255),
    resource_path character varying(2550),
    representation text,
    error character varying(255),
    resource_type character varying(64),
    details_json text
);


ALTER TABLE public.admin_event_entity OWNER TO keycloak;

--
-- Name: associated_policy; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.associated_policy (
    policy_id character varying(36) NOT NULL,
    associated_policy_id character varying(36) NOT NULL
);


ALTER TABLE public.associated_policy OWNER TO keycloak;

--
-- Name: authentication_execution; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.authentication_execution (
    id character varying(36) NOT NULL,
    alias character varying(255),
    authenticator character varying(36),
    realm_id character varying(36),
    flow_id character varying(36),
    requirement integer,
    priority integer,
    authenticator_flow boolean DEFAULT false NOT NULL,
    auth_flow_id character varying(36),
    auth_config character varying(36)
);


ALTER TABLE public.authentication_execution OWNER TO keycloak;

--
-- Name: authentication_flow; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.authentication_flow (
    id character varying(36) NOT NULL,
    alias character varying(255),
    description character varying(255),
    realm_id character varying(36),
    provider_id character varying(36) DEFAULT 'basic-flow'::character varying NOT NULL,
    top_level boolean DEFAULT false NOT NULL,
    built_in boolean DEFAULT false NOT NULL
);


ALTER TABLE public.authentication_flow OWNER TO keycloak;

--
-- Name: authenticator_config; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.authenticator_config (
    id character varying(36) NOT NULL,
    alias character varying(255),
    realm_id character varying(36)
);


ALTER TABLE public.authenticator_config OWNER TO keycloak;

--
-- Name: authenticator_config_entry; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.authenticator_config_entry (
    authenticator_id character varying(36) NOT NULL,
    value text,
    name character varying(255) NOT NULL
);


ALTER TABLE public.authenticator_config_entry OWNER TO keycloak;

--
-- Name: broker_link; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.broker_link (
    identity_provider character varying(255) NOT NULL,
    storage_provider_id character varying(255),
    realm_id character varying(36) NOT NULL,
    broker_user_id character varying(255),
    broker_username character varying(255),
    token text,
    user_id character varying(255) NOT NULL
);


ALTER TABLE public.broker_link OWNER TO keycloak;

--
-- Name: client; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.client (
    id character varying(36) NOT NULL,
    enabled boolean DEFAULT false NOT NULL,
    full_scope_allowed boolean DEFAULT false NOT NULL,
    client_id character varying(255),
    not_before integer,
    public_client boolean DEFAULT false NOT NULL,
    secret character varying(255),
    base_url character varying(255),
    bearer_only boolean DEFAULT false NOT NULL,
    management_url character varying(255),
    surrogate_auth_required boolean DEFAULT false NOT NULL,
    realm_id character varying(36),
    protocol character varying(255),
    node_rereg_timeout integer DEFAULT 0,
    frontchannel_logout boolean DEFAULT false NOT NULL,
    consent_required boolean DEFAULT false NOT NULL,
    name character varying(255),
    service_accounts_enabled boolean DEFAULT false NOT NULL,
    client_authenticator_type character varying(255),
    root_url character varying(255),
    description character varying(255),
    registration_token character varying(255),
    standard_flow_enabled boolean DEFAULT true NOT NULL,
    implicit_flow_enabled boolean DEFAULT false NOT NULL,
    direct_access_grants_enabled boolean DEFAULT false NOT NULL,
    always_display_in_console boolean DEFAULT false NOT NULL
);


ALTER TABLE public.client OWNER TO keycloak;

--
-- Name: client_attributes; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.client_attributes (
    client_id character varying(36) NOT NULL,
    name character varying(255) NOT NULL,
    value text
);


ALTER TABLE public.client_attributes OWNER TO keycloak;

--
-- Name: client_auth_flow_bindings; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.client_auth_flow_bindings (
    client_id character varying(36) NOT NULL,
    flow_id character varying(36),
    binding_name character varying(255) NOT NULL
);


ALTER TABLE public.client_auth_flow_bindings OWNER TO keycloak;

--
-- Name: client_initial_access; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.client_initial_access (
    id character varying(36) NOT NULL,
    realm_id character varying(36) NOT NULL,
    "timestamp" integer,
    expiration integer,
    count integer,
    remaining_count integer
);


ALTER TABLE public.client_initial_access OWNER TO keycloak;

--
-- Name: client_node_registrations; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.client_node_registrations (
    client_id character varying(36) NOT NULL,
    value integer,
    name character varying(255) NOT NULL
);


ALTER TABLE public.client_node_registrations OWNER TO keycloak;

--
-- Name: client_scope; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.client_scope (
    id character varying(36) NOT NULL,
    name character varying(255),
    realm_id character varying(36),
    description character varying(255),
    protocol character varying(255)
);


ALTER TABLE public.client_scope OWNER TO keycloak;

--
-- Name: client_scope_attributes; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.client_scope_attributes (
    scope_id character varying(36) NOT NULL,
    value character varying(2048),
    name character varying(255) NOT NULL
);


ALTER TABLE public.client_scope_attributes OWNER TO keycloak;

--
-- Name: client_scope_client; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.client_scope_client (
    client_id character varying(255) NOT NULL,
    scope_id character varying(255) NOT NULL,
    default_scope boolean DEFAULT false NOT NULL
);


ALTER TABLE public.client_scope_client OWNER TO keycloak;

--
-- Name: client_scope_role_mapping; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.client_scope_role_mapping (
    scope_id character varying(36) NOT NULL,
    role_id character varying(36) NOT NULL
);


ALTER TABLE public.client_scope_role_mapping OWNER TO keycloak;

--
-- Name: component; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.component (
    id character varying(36) NOT NULL,
    name character varying(255),
    parent_id character varying(36),
    provider_id character varying(36),
    provider_type character varying(255),
    realm_id character varying(36),
    sub_type character varying(255)
);


ALTER TABLE public.component OWNER TO keycloak;

--
-- Name: component_config; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.component_config (
    id character varying(36) NOT NULL,
    component_id character varying(36) NOT NULL,
    name character varying(255) NOT NULL,
    value text
);


ALTER TABLE public.component_config OWNER TO keycloak;

--
-- Name: composite_role; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.composite_role (
    composite character varying(36) NOT NULL,
    child_role character varying(36) NOT NULL
);


ALTER TABLE public.composite_role OWNER TO keycloak;

--
-- Name: credential; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.credential (
    id character varying(36) NOT NULL,
    salt bytea,
    type character varying(255),
    user_id character varying(36),
    created_date bigint,
    user_label character varying(255),
    secret_data text,
    credential_data text,
    priority integer,
    version integer DEFAULT 0
);


ALTER TABLE public.credential OWNER TO keycloak;

--
-- Name: databasechangelog; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.databasechangelog (
    id character varying(255) NOT NULL,
    author character varying(255) NOT NULL,
    filename character varying(255) NOT NULL,
    dateexecuted timestamp without time zone NOT NULL,
    orderexecuted integer NOT NULL,
    exectype character varying(10) NOT NULL,
    md5sum character varying(35),
    description character varying(255),
    comments character varying(255),
    tag character varying(255),
    liquibase character varying(20),
    contexts character varying(255),
    labels character varying(255),
    deployment_id character varying(10)
);


ALTER TABLE public.databasechangelog OWNER TO keycloak;

--
-- Name: databasechangeloglock; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.databasechangeloglock (
    id integer NOT NULL,
    locked boolean NOT NULL,
    lockgranted timestamp without time zone,
    lockedby character varying(255)
);


ALTER TABLE public.databasechangeloglock OWNER TO keycloak;

--
-- Name: default_client_scope; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.default_client_scope (
    realm_id character varying(36) NOT NULL,
    scope_id character varying(36) NOT NULL,
    default_scope boolean DEFAULT false NOT NULL
);


ALTER TABLE public.default_client_scope OWNER TO keycloak;

--
-- Name: event_entity; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.event_entity (
    id character varying(36) NOT NULL,
    client_id character varying(255),
    details_json character varying(2550),
    error character varying(255),
    ip_address character varying(255),
    realm_id character varying(255),
    session_id character varying(255),
    event_time bigint,
    type character varying(255),
    user_id character varying(255),
    details_json_long_value text
);


ALTER TABLE public.event_entity OWNER TO keycloak;

--
-- Name: fed_user_attribute; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.fed_user_attribute (
    id character varying(36) NOT NULL,
    name character varying(255) NOT NULL,
    user_id character varying(255) NOT NULL,
    realm_id character varying(36) NOT NULL,
    storage_provider_id character varying(36),
    value character varying(2024),
    long_value_hash bytea,
    long_value_hash_lower_case bytea,
    long_value text
);


ALTER TABLE public.fed_user_attribute OWNER TO keycloak;

--
-- Name: fed_user_consent; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.fed_user_consent (
    id character varying(36) NOT NULL,
    client_id character varying(255),
    user_id character varying(255) NOT NULL,
    realm_id character varying(36) NOT NULL,
    storage_provider_id character varying(36),
    created_date bigint,
    last_updated_date bigint,
    client_storage_provider character varying(36),
    external_client_id character varying(255)
);


ALTER TABLE public.fed_user_consent OWNER TO keycloak;

--
-- Name: fed_user_consent_cl_scope; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.fed_user_consent_cl_scope (
    user_consent_id character varying(36) NOT NULL,
    scope_id character varying(36) NOT NULL
);


ALTER TABLE public.fed_user_consent_cl_scope OWNER TO keycloak;

--
-- Name: fed_user_credential; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.fed_user_credential (
    id character varying(36) NOT NULL,
    salt bytea,
    type character varying(255),
    created_date bigint,
    user_id character varying(255) NOT NULL,
    realm_id character varying(36) NOT NULL,
    storage_provider_id character varying(36),
    user_label character varying(255),
    secret_data text,
    credential_data text,
    priority integer
);


ALTER TABLE public.fed_user_credential OWNER TO keycloak;

--
-- Name: fed_user_group_membership; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.fed_user_group_membership (
    group_id character varying(36) NOT NULL,
    user_id character varying(255) NOT NULL,
    realm_id character varying(36) NOT NULL,
    storage_provider_id character varying(36)
);


ALTER TABLE public.fed_user_group_membership OWNER TO keycloak;

--
-- Name: fed_user_required_action; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.fed_user_required_action (
    required_action character varying(255) DEFAULT ' '::character varying NOT NULL,
    user_id character varying(255) NOT NULL,
    realm_id character varying(36) NOT NULL,
    storage_provider_id character varying(36)
);


ALTER TABLE public.fed_user_required_action OWNER TO keycloak;

--
-- Name: fed_user_role_mapping; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.fed_user_role_mapping (
    role_id character varying(36) NOT NULL,
    user_id character varying(255) NOT NULL,
    realm_id character varying(36) NOT NULL,
    storage_provider_id character varying(36)
);


ALTER TABLE public.fed_user_role_mapping OWNER TO keycloak;

--
-- Name: federated_identity; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.federated_identity (
    identity_provider character varying(255) NOT NULL,
    realm_id character varying(36),
    federated_user_id character varying(255),
    federated_username character varying(255),
    token text,
    user_id character varying(36) NOT NULL
);


ALTER TABLE public.federated_identity OWNER TO keycloak;

--
-- Name: federated_user; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.federated_user (
    id character varying(255) NOT NULL,
    storage_provider_id character varying(255),
    realm_id character varying(36) NOT NULL
);


ALTER TABLE public.federated_user OWNER TO keycloak;

--
-- Name: group_attribute; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.group_attribute (
    id character varying(36) DEFAULT 'sybase-needs-something-here'::character varying NOT NULL,
    name character varying(255) NOT NULL,
    value character varying(255),
    group_id character varying(36) NOT NULL
);


ALTER TABLE public.group_attribute OWNER TO keycloak;

--
-- Name: group_role_mapping; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.group_role_mapping (
    role_id character varying(36) NOT NULL,
    group_id character varying(36) NOT NULL
);


ALTER TABLE public.group_role_mapping OWNER TO keycloak;

--
-- Name: identity_provider; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.identity_provider (
    internal_id character varying(36) NOT NULL,
    enabled boolean DEFAULT false NOT NULL,
    provider_alias character varying(255),
    provider_id character varying(255),
    store_token boolean DEFAULT false NOT NULL,
    authenticate_by_default boolean DEFAULT false NOT NULL,
    realm_id character varying(36),
    add_token_role boolean DEFAULT true NOT NULL,
    trust_email boolean DEFAULT false NOT NULL,
    first_broker_login_flow_id character varying(36),
    post_broker_login_flow_id character varying(36),
    provider_display_name character varying(255),
    link_only boolean DEFAULT false NOT NULL,
    organization_id character varying(255),
    hide_on_login boolean DEFAULT false
);


ALTER TABLE public.identity_provider OWNER TO keycloak;

--
-- Name: identity_provider_config; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.identity_provider_config (
    identity_provider_id character varying(36) NOT NULL,
    value text,
    name character varying(255) NOT NULL
);


ALTER TABLE public.identity_provider_config OWNER TO keycloak;

--
-- Name: identity_provider_mapper; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.identity_provider_mapper (
    id character varying(36) NOT NULL,
    name character varying(255) NOT NULL,
    idp_alias character varying(255) NOT NULL,
    idp_mapper_name character varying(255) NOT NULL,
    realm_id character varying(36) NOT NULL
);


ALTER TABLE public.identity_provider_mapper OWNER TO keycloak;

--
-- Name: idp_mapper_config; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.idp_mapper_config (
    idp_mapper_id character varying(36) NOT NULL,
    value text,
    name character varying(255) NOT NULL
);


ALTER TABLE public.idp_mapper_config OWNER TO keycloak;

--
-- Name: jgroups_ping; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.jgroups_ping (
    address character varying(200) NOT NULL,
    name character varying(200),
    cluster_name character varying(200) NOT NULL,
    ip character varying(200) NOT NULL,
    coord boolean
);


ALTER TABLE public.jgroups_ping OWNER TO keycloak;

--
-- Name: keycloak_group; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.keycloak_group (
    id character varying(36) NOT NULL,
    name character varying(255),
    parent_group character varying(36) NOT NULL,
    realm_id character varying(36),
    type integer DEFAULT 0 NOT NULL,
    description character varying(255)
);


ALTER TABLE public.keycloak_group OWNER TO keycloak;

--
-- Name: keycloak_role; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.keycloak_role (
    id character varying(36) NOT NULL,
    client_realm_constraint character varying(255),
    client_role boolean DEFAULT false NOT NULL,
    description character varying(255),
    name character varying(255),
    realm_id character varying(255),
    client character varying(36),
    realm character varying(36)
);


ALTER TABLE public.keycloak_role OWNER TO keycloak;

--
-- Name: migration_model; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.migration_model (
    id character varying(36) NOT NULL,
    version character varying(36),
    update_time bigint DEFAULT 0 NOT NULL
);


ALTER TABLE public.migration_model OWNER TO keycloak;

--
-- Name: offline_client_session; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.offline_client_session (
    user_session_id character varying(36) NOT NULL,
    client_id character varying(255) NOT NULL,
    offline_flag character varying(4) NOT NULL,
    "timestamp" integer,
    data text,
    client_storage_provider character varying(36) DEFAULT 'local'::character varying NOT NULL,
    external_client_id character varying(255) DEFAULT 'local'::character varying NOT NULL,
    version integer DEFAULT 0
);


ALTER TABLE public.offline_client_session OWNER TO keycloak;

--
-- Name: offline_user_session; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.offline_user_session (
    user_session_id character varying(36) NOT NULL,
    user_id character varying(255) NOT NULL,
    realm_id character varying(36) NOT NULL,
    created_on integer NOT NULL,
    offline_flag character varying(4) NOT NULL,
    data text,
    last_session_refresh integer DEFAULT 0 NOT NULL,
    broker_session_id character varying(1024),
    version integer DEFAULT 0
);


ALTER TABLE public.offline_user_session OWNER TO keycloak;

--
-- Name: org; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.org (
    id character varying(255) NOT NULL,
    enabled boolean NOT NULL,
    realm_id character varying(255) NOT NULL,
    group_id character varying(255) NOT NULL,
    name character varying(255) NOT NULL,
    description character varying(4000),
    alias character varying(255) NOT NULL,
    redirect_url character varying(2048)
);


ALTER TABLE public.org OWNER TO keycloak;

--
-- Name: org_domain; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.org_domain (
    id character varying(36) NOT NULL,
    name character varying(255) NOT NULL,
    verified boolean NOT NULL,
    org_id character varying(255) NOT NULL
);


ALTER TABLE public.org_domain OWNER TO keycloak;

--
-- Name: policy_config; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.policy_config (
    policy_id character varying(36) NOT NULL,
    name character varying(255) NOT NULL,
    value text
);


ALTER TABLE public.policy_config OWNER TO keycloak;

--
-- Name: protocol_mapper; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.protocol_mapper (
    id character varying(36) NOT NULL,
    name character varying(255) NOT NULL,
    protocol character varying(255) NOT NULL,
    protocol_mapper_name character varying(255) NOT NULL,
    client_id character varying(36),
    client_scope_id character varying(36)
);


ALTER TABLE public.protocol_mapper OWNER TO keycloak;

--
-- Name: protocol_mapper_config; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.protocol_mapper_config (
    protocol_mapper_id character varying(36) NOT NULL,
    value text,
    name character varying(255) NOT NULL
);


ALTER TABLE public.protocol_mapper_config OWNER TO keycloak;

--
-- Name: realm; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.realm (
    id character varying(36) NOT NULL,
    access_code_lifespan integer,
    user_action_lifespan integer,
    access_token_lifespan integer,
    account_theme character varying(255),
    admin_theme character varying(255),
    email_theme character varying(255),
    enabled boolean DEFAULT false NOT NULL,
    events_enabled boolean DEFAULT false NOT NULL,
    events_expiration bigint,
    login_theme character varying(255),
    name character varying(255),
    not_before integer,
    password_policy character varying(2550),
    registration_allowed boolean DEFAULT false NOT NULL,
    remember_me boolean DEFAULT false NOT NULL,
    reset_password_allowed boolean DEFAULT false NOT NULL,
    social boolean DEFAULT false NOT NULL,
    ssl_required character varying(255),
    sso_idle_timeout integer,
    sso_max_lifespan integer,
    update_profile_on_soc_login boolean DEFAULT false NOT NULL,
    verify_email boolean DEFAULT false NOT NULL,
    master_admin_client character varying(36),
    login_lifespan integer,
    internationalization_enabled boolean DEFAULT false NOT NULL,
    default_locale character varying(255),
    reg_email_as_username boolean DEFAULT false NOT NULL,
    admin_events_enabled boolean DEFAULT false NOT NULL,
    admin_events_details_enabled boolean DEFAULT false NOT NULL,
    edit_username_allowed boolean DEFAULT false NOT NULL,
    otp_policy_counter integer DEFAULT 0,
    otp_policy_window integer DEFAULT 1,
    otp_policy_period integer DEFAULT 30,
    otp_policy_digits integer DEFAULT 6,
    otp_policy_alg character varying(36) DEFAULT 'HmacSHA1'::character varying,
    otp_policy_type character varying(36) DEFAULT 'totp'::character varying,
    browser_flow character varying(36),
    registration_flow character varying(36),
    direct_grant_flow character varying(36),
    reset_credentials_flow character varying(36),
    client_auth_flow character varying(36),
    offline_session_idle_timeout integer DEFAULT 0,
    revoke_refresh_token boolean DEFAULT false NOT NULL,
    access_token_life_implicit integer DEFAULT 0,
    login_with_email_allowed boolean DEFAULT true NOT NULL,
    duplicate_emails_allowed boolean DEFAULT false NOT NULL,
    docker_auth_flow character varying(36),
    refresh_token_max_reuse integer DEFAULT 0,
    allow_user_managed_access boolean DEFAULT false NOT NULL,
    sso_max_lifespan_remember_me integer DEFAULT 0 NOT NULL,
    sso_idle_timeout_remember_me integer DEFAULT 0 NOT NULL,
    default_role character varying(255)
);


ALTER TABLE public.realm OWNER TO keycloak;

--
-- Name: realm_attribute; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.realm_attribute (
    name character varying(255) NOT NULL,
    realm_id character varying(36) NOT NULL,
    value text
);


ALTER TABLE public.realm_attribute OWNER TO keycloak;

--
-- Name: realm_default_groups; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.realm_default_groups (
    realm_id character varying(36) NOT NULL,
    group_id character varying(36) NOT NULL
);


ALTER TABLE public.realm_default_groups OWNER TO keycloak;

--
-- Name: realm_enabled_event_types; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.realm_enabled_event_types (
    realm_id character varying(36) NOT NULL,
    value character varying(255) NOT NULL
);


ALTER TABLE public.realm_enabled_event_types OWNER TO keycloak;

--
-- Name: realm_events_listeners; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.realm_events_listeners (
    realm_id character varying(36) NOT NULL,
    value character varying(255) NOT NULL
);


ALTER TABLE public.realm_events_listeners OWNER TO keycloak;

--
-- Name: realm_localizations; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.realm_localizations (
    realm_id character varying(255) NOT NULL,
    locale character varying(255) NOT NULL,
    texts text NOT NULL
);


ALTER TABLE public.realm_localizations OWNER TO keycloak;

--
-- Name: realm_required_credential; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.realm_required_credential (
    type character varying(255) NOT NULL,
    form_label character varying(255),
    input boolean DEFAULT false NOT NULL,
    secret boolean DEFAULT false NOT NULL,
    realm_id character varying(36) NOT NULL
);


ALTER TABLE public.realm_required_credential OWNER TO keycloak;

--
-- Name: realm_smtp_config; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.realm_smtp_config (
    realm_id character varying(36) NOT NULL,
    value character varying(255),
    name character varying(255) NOT NULL
);


ALTER TABLE public.realm_smtp_config OWNER TO keycloak;

--
-- Name: realm_supported_locales; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.realm_supported_locales (
    realm_id character varying(36) NOT NULL,
    value character varying(255) NOT NULL
);


ALTER TABLE public.realm_supported_locales OWNER TO keycloak;

--
-- Name: redirect_uris; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.redirect_uris (
    client_id character varying(36) NOT NULL,
    value character varying(255) NOT NULL
);


ALTER TABLE public.redirect_uris OWNER TO keycloak;

--
-- Name: required_action_config; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.required_action_config (
    required_action_id character varying(36) NOT NULL,
    value text,
    name character varying(255) NOT NULL
);


ALTER TABLE public.required_action_config OWNER TO keycloak;

--
-- Name: required_action_provider; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.required_action_provider (
    id character varying(36) NOT NULL,
    alias character varying(255),
    name character varying(255),
    realm_id character varying(36),
    enabled boolean DEFAULT false NOT NULL,
    default_action boolean DEFAULT false NOT NULL,
    provider_id character varying(255),
    priority integer
);


ALTER TABLE public.required_action_provider OWNER TO keycloak;

--
-- Name: resource_attribute; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.resource_attribute (
    id character varying(36) DEFAULT 'sybase-needs-something-here'::character varying NOT NULL,
    name character varying(255) NOT NULL,
    value character varying(255),
    resource_id character varying(36) NOT NULL
);


ALTER TABLE public.resource_attribute OWNER TO keycloak;

--
-- Name: resource_policy; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.resource_policy (
    resource_id character varying(36) NOT NULL,
    policy_id character varying(36) NOT NULL
);


ALTER TABLE public.resource_policy OWNER TO keycloak;

--
-- Name: resource_scope; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.resource_scope (
    resource_id character varying(36) NOT NULL,
    scope_id character varying(36) NOT NULL
);


ALTER TABLE public.resource_scope OWNER TO keycloak;

--
-- Name: resource_server; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.resource_server (
    id character varying(36) NOT NULL,
    allow_rs_remote_mgmt boolean DEFAULT false NOT NULL,
    policy_enforce_mode smallint NOT NULL,
    decision_strategy smallint DEFAULT 1 NOT NULL
);


ALTER TABLE public.resource_server OWNER TO keycloak;

--
-- Name: resource_server_perm_ticket; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.resource_server_perm_ticket (
    id character varying(36) NOT NULL,
    owner character varying(255) NOT NULL,
    requester character varying(255) NOT NULL,
    created_timestamp bigint NOT NULL,
    granted_timestamp bigint,
    resource_id character varying(36) NOT NULL,
    scope_id character varying(36),
    resource_server_id character varying(36) NOT NULL,
    policy_id character varying(36)
);


ALTER TABLE public.resource_server_perm_ticket OWNER TO keycloak;

--
-- Name: resource_server_policy; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.resource_server_policy (
    id character varying(36) NOT NULL,
    name character varying(255) NOT NULL,
    description character varying(255),
    type character varying(255) NOT NULL,
    decision_strategy smallint,
    logic smallint,
    resource_server_id character varying(36) NOT NULL,
    owner character varying(255)
);


ALTER TABLE public.resource_server_policy OWNER TO keycloak;

--
-- Name: resource_server_resource; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.resource_server_resource (
    id character varying(36) NOT NULL,
    name character varying(255) NOT NULL,
    type character varying(255),
    icon_uri character varying(255),
    owner character varying(255) NOT NULL,
    resource_server_id character varying(36) NOT NULL,
    owner_managed_access boolean DEFAULT false NOT NULL,
    display_name character varying(255)
);


ALTER TABLE public.resource_server_resource OWNER TO keycloak;

--
-- Name: resource_server_scope; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.resource_server_scope (
    id character varying(36) NOT NULL,
    name character varying(255) NOT NULL,
    icon_uri character varying(255),
    resource_server_id character varying(36) NOT NULL,
    display_name character varying(255)
);


ALTER TABLE public.resource_server_scope OWNER TO keycloak;

--
-- Name: resource_uris; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.resource_uris (
    resource_id character varying(36) NOT NULL,
    value character varying(255) NOT NULL
);


ALTER TABLE public.resource_uris OWNER TO keycloak;

--
-- Name: revoked_token; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.revoked_token (
    id character varying(255) NOT NULL,
    expire bigint NOT NULL
);


ALTER TABLE public.revoked_token OWNER TO keycloak;

--
-- Name: role_attribute; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.role_attribute (
    id character varying(36) NOT NULL,
    role_id character varying(36) NOT NULL,
    name character varying(255) NOT NULL,
    value character varying(255)
);


ALTER TABLE public.role_attribute OWNER TO keycloak;

--
-- Name: scope_mapping; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.scope_mapping (
    client_id character varying(36) NOT NULL,
    role_id character varying(36) NOT NULL
);


ALTER TABLE public.scope_mapping OWNER TO keycloak;

--
-- Name: scope_policy; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.scope_policy (
    scope_id character varying(36) NOT NULL,
    policy_id character varying(36) NOT NULL
);


ALTER TABLE public.scope_policy OWNER TO keycloak;

--
-- Name: server_config; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.server_config (
    server_config_key character varying(255) NOT NULL,
    value text NOT NULL,
    version integer DEFAULT 0
);


ALTER TABLE public.server_config OWNER TO keycloak;

--
-- Name: user_attribute; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.user_attribute (
    name character varying(255) NOT NULL,
    value character varying(255),
    user_id character varying(36) NOT NULL,
    id character varying(36) DEFAULT 'sybase-needs-something-here'::character varying NOT NULL,
    long_value_hash bytea,
    long_value_hash_lower_case bytea,
    long_value text
);


ALTER TABLE public.user_attribute OWNER TO keycloak;

--
-- Name: user_consent; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.user_consent (
    id character varying(36) NOT NULL,
    client_id character varying(255),
    user_id character varying(36) NOT NULL,
    created_date bigint,
    last_updated_date bigint,
    client_storage_provider character varying(36),
    external_client_id character varying(255)
);


ALTER TABLE public.user_consent OWNER TO keycloak;

--
-- Name: user_consent_client_scope; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.user_consent_client_scope (
    user_consent_id character varying(36) NOT NULL,
    scope_id character varying(36) NOT NULL
);


ALTER TABLE public.user_consent_client_scope OWNER TO keycloak;

--
-- Name: user_entity; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.user_entity (
    id character varying(36) NOT NULL,
    email character varying(255),
    email_constraint character varying(255),
    email_verified boolean DEFAULT false NOT NULL,
    enabled boolean DEFAULT false NOT NULL,
    federation_link character varying(255),
    first_name character varying(255),
    last_name character varying(255),
    realm_id character varying(255),
    username character varying(255),
    created_timestamp bigint,
    service_account_client_link character varying(255),
    not_before integer DEFAULT 0 NOT NULL
);


ALTER TABLE public.user_entity OWNER TO keycloak;

--
-- Name: user_federation_config; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.user_federation_config (
    user_federation_provider_id character varying(36) NOT NULL,
    value character varying(255),
    name character varying(255) NOT NULL
);


ALTER TABLE public.user_federation_config OWNER TO keycloak;

--
-- Name: user_federation_mapper; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.user_federation_mapper (
    id character varying(36) NOT NULL,
    name character varying(255) NOT NULL,
    federation_provider_id character varying(36) NOT NULL,
    federation_mapper_type character varying(255) NOT NULL,
    realm_id character varying(36) NOT NULL
);


ALTER TABLE public.user_federation_mapper OWNER TO keycloak;

--
-- Name: user_federation_mapper_config; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.user_federation_mapper_config (
    user_federation_mapper_id character varying(36) NOT NULL,
    value character varying(255),
    name character varying(255) NOT NULL
);


ALTER TABLE public.user_federation_mapper_config OWNER TO keycloak;

--
-- Name: user_federation_provider; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.user_federation_provider (
    id character varying(36) NOT NULL,
    changed_sync_period integer,
    display_name character varying(255),
    full_sync_period integer,
    last_sync integer,
    priority integer,
    provider_name character varying(255),
    realm_id character varying(36)
);


ALTER TABLE public.user_federation_provider OWNER TO keycloak;

--
-- Name: user_group_membership; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.user_group_membership (
    group_id character varying(36) NOT NULL,
    user_id character varying(36) NOT NULL,
    membership_type character varying(255) NOT NULL
);


ALTER TABLE public.user_group_membership OWNER TO keycloak;

--
-- Name: user_required_action; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.user_required_action (
    user_id character varying(36) NOT NULL,
    required_action character varying(255) DEFAULT ' '::character varying NOT NULL
);


ALTER TABLE public.user_required_action OWNER TO keycloak;

--
-- Name: user_role_mapping; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.user_role_mapping (
    role_id character varying(255) NOT NULL,
    user_id character varying(36) NOT NULL
);


ALTER TABLE public.user_role_mapping OWNER TO keycloak;

--
-- Name: web_origins; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.web_origins (
    client_id character varying(36) NOT NULL,
    value character varying(255) NOT NULL
);


ALTER TABLE public.web_origins OWNER TO keycloak;

--
-- Name: workflow_state; Type: TABLE; Schema: public; Owner: keycloak
--

CREATE TABLE public.workflow_state (
    execution_id character varying(255) NOT NULL,
    resource_id character varying(255) NOT NULL,
    workflow_id character varying(255) NOT NULL,
    workflow_provider_id character varying(255),
    resource_type character varying(255),
    scheduled_step_id character varying(255),
    scheduled_step_timestamp bigint
);


ALTER TABLE public.workflow_state OWNER TO keycloak;

--
-- Data for Name: admin_event_entity; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.admin_event_entity (id, admin_event_time, realm_id, operation_type, auth_realm_id, auth_client_id, auth_user_id, ip_address, resource_path, representation, error, resource_type, details_json) FROM stdin;
\.


--
-- Data for Name: associated_policy; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.associated_policy (policy_id, associated_policy_id) FROM stdin;
\.


--
-- Data for Name: authentication_execution; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.authentication_execution (id, alias, authenticator, realm_id, flow_id, requirement, priority, authenticator_flow, auth_flow_id, auth_config) FROM stdin;
af51bee3-c707-4e2c-a974-d3616a4d98de	\N	auth-cookie	4d0f72ca-22f7-4629-8072-19b75e031b32	889b5e16-e68f-47b8-ae11-ac59da4bebf8	2	10	f	\N	\N
75988c17-c387-474b-b4c3-4586a7713f86	\N	auth-spnego	4d0f72ca-22f7-4629-8072-19b75e031b32	889b5e16-e68f-47b8-ae11-ac59da4bebf8	3	20	f	\N	\N
3f8b3918-41ea-41d8-b911-bab6af70c722	\N	identity-provider-redirector	4d0f72ca-22f7-4629-8072-19b75e031b32	889b5e16-e68f-47b8-ae11-ac59da4bebf8	2	25	f	\N	\N
3a512560-32d5-477c-b7a2-400c4b295a65	\N	\N	4d0f72ca-22f7-4629-8072-19b75e031b32	889b5e16-e68f-47b8-ae11-ac59da4bebf8	2	30	t	8b822df9-ef80-490c-9c5b-6fedba0731ba	\N
85d9846a-e062-4908-b5eb-e6950b9a5a5b	\N	auth-username-password-form	4d0f72ca-22f7-4629-8072-19b75e031b32	8b822df9-ef80-490c-9c5b-6fedba0731ba	0	10	f	\N	\N
089a3de9-8a8f-4e4e-af77-47572b1883b8	\N	\N	4d0f72ca-22f7-4629-8072-19b75e031b32	8b822df9-ef80-490c-9c5b-6fedba0731ba	1	20	t	ce2be311-0aa3-4e1a-967a-09090cd65d5d	\N
8a9b8af2-b3bd-49af-9f1e-43953cbca10a	\N	conditional-user-configured	4d0f72ca-22f7-4629-8072-19b75e031b32	ce2be311-0aa3-4e1a-967a-09090cd65d5d	0	10	f	\N	\N
cf881530-329e-4fd8-bf5e-41879ccd8915	\N	conditional-credential	4d0f72ca-22f7-4629-8072-19b75e031b32	ce2be311-0aa3-4e1a-967a-09090cd65d5d	0	20	f	\N	4a7374b9-a63a-4bc2-a656-886e787ce004
e027285b-e229-4f9c-83e8-5aa00417230a	\N	auth-otp-form	4d0f72ca-22f7-4629-8072-19b75e031b32	ce2be311-0aa3-4e1a-967a-09090cd65d5d	2	30	f	\N	\N
fd596a04-b04f-41f0-ab73-37562776399a	\N	webauthn-authenticator	4d0f72ca-22f7-4629-8072-19b75e031b32	ce2be311-0aa3-4e1a-967a-09090cd65d5d	3	40	f	\N	\N
217137de-ec13-4dc6-84b7-c283ec34adac	\N	auth-recovery-authn-code-form	4d0f72ca-22f7-4629-8072-19b75e031b32	ce2be311-0aa3-4e1a-967a-09090cd65d5d	3	50	f	\N	\N
ea7c2d9c-0909-4cb2-99b5-6d0581e97754	\N	direct-grant-validate-username	4d0f72ca-22f7-4629-8072-19b75e031b32	e6130b65-d49d-4795-9cdb-03f191038166	0	10	f	\N	\N
4ef60cfc-3a2d-4a28-9b5b-0b60eb416908	\N	direct-grant-validate-password	4d0f72ca-22f7-4629-8072-19b75e031b32	e6130b65-d49d-4795-9cdb-03f191038166	0	20	f	\N	\N
0c52d643-8041-443f-b444-81b22de201b1	\N	\N	4d0f72ca-22f7-4629-8072-19b75e031b32	e6130b65-d49d-4795-9cdb-03f191038166	1	30	t	becb1320-6981-45fe-b506-58999d7f8961	\N
a01ebb95-521a-4e20-9152-0922f7925ba5	\N	conditional-user-configured	4d0f72ca-22f7-4629-8072-19b75e031b32	becb1320-6981-45fe-b506-58999d7f8961	0	10	f	\N	\N
d4741dab-2494-4d65-969f-68c7385b2a24	\N	direct-grant-validate-otp	4d0f72ca-22f7-4629-8072-19b75e031b32	becb1320-6981-45fe-b506-58999d7f8961	0	20	f	\N	\N
9f48eb7f-c479-4aee-8c53-fe755ef60c1b	\N	registration-page-form	4d0f72ca-22f7-4629-8072-19b75e031b32	c5634811-e948-4718-a862-f3fed28bc6fd	0	10	t	657c213e-d596-487d-9f8a-baaeb189cb8c	\N
4d6e1685-4201-4823-955c-9c54c9d3ccbc	\N	registration-user-creation	4d0f72ca-22f7-4629-8072-19b75e031b32	657c213e-d596-487d-9f8a-baaeb189cb8c	0	20	f	\N	\N
1cb7f9ed-fd28-4abd-83a2-4e8af94a2967	\N	registration-password-action	4d0f72ca-22f7-4629-8072-19b75e031b32	657c213e-d596-487d-9f8a-baaeb189cb8c	0	50	f	\N	\N
d36cd36c-edff-494a-be5b-a9d5c7fbee8d	\N	registration-recaptcha-action	4d0f72ca-22f7-4629-8072-19b75e031b32	657c213e-d596-487d-9f8a-baaeb189cb8c	3	60	f	\N	\N
58ffd529-393c-4058-ac0b-1646042c186f	\N	registration-terms-and-conditions	4d0f72ca-22f7-4629-8072-19b75e031b32	657c213e-d596-487d-9f8a-baaeb189cb8c	3	70	f	\N	\N
12468d71-1fac-450c-8917-127bd704be3f	\N	reset-credentials-choose-user	4d0f72ca-22f7-4629-8072-19b75e031b32	4aa79305-39fe-4f91-a30d-029c4ede6981	0	10	f	\N	\N
0754225e-19db-4234-bcfb-c4d0b7064a46	\N	reset-credential-email	4d0f72ca-22f7-4629-8072-19b75e031b32	4aa79305-39fe-4f91-a30d-029c4ede6981	0	20	f	\N	\N
a1fc1bff-45db-4c16-87fe-da2d27a73b7d	\N	reset-password	4d0f72ca-22f7-4629-8072-19b75e031b32	4aa79305-39fe-4f91-a30d-029c4ede6981	0	30	f	\N	\N
ff678e0e-7224-40bb-a88b-2cc21f0fbc74	\N	\N	4d0f72ca-22f7-4629-8072-19b75e031b32	4aa79305-39fe-4f91-a30d-029c4ede6981	1	40	t	2998b4da-2ce8-40e1-aab9-d72a5f2a2c7b	\N
98c69d66-4596-405b-8bb3-011926458313	\N	conditional-user-configured	4d0f72ca-22f7-4629-8072-19b75e031b32	2998b4da-2ce8-40e1-aab9-d72a5f2a2c7b	0	10	f	\N	\N
80059254-10c1-419d-9264-ea81a8a7541e	\N	reset-otp	4d0f72ca-22f7-4629-8072-19b75e031b32	2998b4da-2ce8-40e1-aab9-d72a5f2a2c7b	0	20	f	\N	\N
ab30cb10-9434-4324-b528-ab9f14ee3de5	\N	client-secret	4d0f72ca-22f7-4629-8072-19b75e031b32	6b282ed2-f651-491e-a1a9-e18ebe9d730a	2	10	f	\N	\N
6bfea6a5-4d77-4697-954f-60b5090bcd60	\N	client-jwt	4d0f72ca-22f7-4629-8072-19b75e031b32	6b282ed2-f651-491e-a1a9-e18ebe9d730a	2	20	f	\N	\N
6772a363-0a23-4d0b-88a9-11498318389a	\N	client-secret-jwt	4d0f72ca-22f7-4629-8072-19b75e031b32	6b282ed2-f651-491e-a1a9-e18ebe9d730a	2	30	f	\N	\N
34c5724b-397a-4d98-8e15-f9bb3ba6c21b	\N	client-x509	4d0f72ca-22f7-4629-8072-19b75e031b32	6b282ed2-f651-491e-a1a9-e18ebe9d730a	2	40	f	\N	\N
9c2d84d3-1ae3-461e-859c-a04af81acab9	\N	federated-jwt	4d0f72ca-22f7-4629-8072-19b75e031b32	6b282ed2-f651-491e-a1a9-e18ebe9d730a	2	50	f	\N	\N
65dde598-2e53-48e6-9fdd-59fc89fff252	\N	idp-review-profile	4d0f72ca-22f7-4629-8072-19b75e031b32	f64bd5f2-b355-4bb2-9b4d-87805bb29af3	0	10	f	\N	b31d0a30-e8b1-4b6a-a655-e65c7b2f75d2
bf51228e-621b-4e5a-a4c9-ac06792c0f5c	\N	\N	4d0f72ca-22f7-4629-8072-19b75e031b32	f64bd5f2-b355-4bb2-9b4d-87805bb29af3	0	20	t	07d540aa-f9fe-4752-8807-bbe924d73a3c	\N
42e9d335-9485-4994-b70d-54ae144f30a7	\N	idp-create-user-if-unique	4d0f72ca-22f7-4629-8072-19b75e031b32	07d540aa-f9fe-4752-8807-bbe924d73a3c	2	10	f	\N	7fc3f29f-8527-462a-bb39-c0ea0532b765
8c74239c-992f-4f6b-beea-13d045dcace7	\N	\N	4d0f72ca-22f7-4629-8072-19b75e031b32	07d540aa-f9fe-4752-8807-bbe924d73a3c	2	20	t	7d36cffb-1069-45fb-ae33-ede6d48d7dbb	\N
93f56abf-090b-4a7d-9365-bf4034143b1b	\N	idp-confirm-link	4d0f72ca-22f7-4629-8072-19b75e031b32	7d36cffb-1069-45fb-ae33-ede6d48d7dbb	0	10	f	\N	\N
d759cde6-f7c0-486f-ac63-3964c1305890	\N	\N	4d0f72ca-22f7-4629-8072-19b75e031b32	7d36cffb-1069-45fb-ae33-ede6d48d7dbb	0	20	t	f5276f5f-f7f3-46e9-b3a7-e1d6755a47c4	\N
95e3d602-01ed-4d9d-82a6-04f23d0bec34	\N	idp-email-verification	4d0f72ca-22f7-4629-8072-19b75e031b32	f5276f5f-f7f3-46e9-b3a7-e1d6755a47c4	2	10	f	\N	\N
5c940f51-c62d-4aa4-9d46-d13513a4cd69	\N	\N	4d0f72ca-22f7-4629-8072-19b75e031b32	f5276f5f-f7f3-46e9-b3a7-e1d6755a47c4	2	20	t	cc4fbc16-361a-4dc0-923c-af627420bfa1	\N
4c36a1b2-d6a1-4cda-b78b-0b6662d08fca	\N	idp-username-password-form	4d0f72ca-22f7-4629-8072-19b75e031b32	cc4fbc16-361a-4dc0-923c-af627420bfa1	0	10	f	\N	\N
72d2472a-eb38-49bd-b1c3-c9e6246b75e3	\N	\N	4d0f72ca-22f7-4629-8072-19b75e031b32	cc4fbc16-361a-4dc0-923c-af627420bfa1	1	20	t	65c2e2df-a3e4-4847-817f-74b2f8ae10e7	\N
e5c4e543-408b-45c6-9964-9b22ea8bc14b	\N	conditional-user-configured	4d0f72ca-22f7-4629-8072-19b75e031b32	65c2e2df-a3e4-4847-817f-74b2f8ae10e7	0	10	f	\N	\N
fd0312f7-b858-4b83-b1e5-95b47bddf25b	\N	conditional-credential	4d0f72ca-22f7-4629-8072-19b75e031b32	65c2e2df-a3e4-4847-817f-74b2f8ae10e7	0	20	f	\N	8cfcc765-30d6-45bd-9965-5b166271c133
901d649b-4a37-4065-ad88-8f5a5f827c20	\N	auth-otp-form	4d0f72ca-22f7-4629-8072-19b75e031b32	65c2e2df-a3e4-4847-817f-74b2f8ae10e7	2	30	f	\N	\N
9762cca9-b555-4e32-9917-d445586420e6	\N	webauthn-authenticator	4d0f72ca-22f7-4629-8072-19b75e031b32	65c2e2df-a3e4-4847-817f-74b2f8ae10e7	3	40	f	\N	\N
c057faaa-b084-4abb-ab10-62cb72c833fb	\N	auth-recovery-authn-code-form	4d0f72ca-22f7-4629-8072-19b75e031b32	65c2e2df-a3e4-4847-817f-74b2f8ae10e7	3	50	f	\N	\N
8d79eafd-2168-45bf-8e6d-4b7b5a30d4aa	\N	http-basic-authenticator	4d0f72ca-22f7-4629-8072-19b75e031b32	3e448913-ee64-452e-bf5a-1ead8e3369d2	0	10	f	\N	\N
74e05de7-76d8-4171-97dc-adc91e837992	\N	docker-http-basic-authenticator	4d0f72ca-22f7-4629-8072-19b75e031b32	938a411b-fefe-4067-9366-b1edb7ee4a2a	0	10	f	\N	\N
35dbe7be-506c-4695-84ac-29f749e48d81	\N	auth-cookie	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	ec5ae1d7-e427-4c44-89a1-3a5437de38c2	2	10	f	\N	\N
049ba1a8-0301-4378-9601-b4f18961d6ec	\N	auth-spnego	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	ec5ae1d7-e427-4c44-89a1-3a5437de38c2	3	20	f	\N	\N
91de3f30-4629-4b0d-b2bf-f7cdf75343f6	\N	identity-provider-redirector	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	ec5ae1d7-e427-4c44-89a1-3a5437de38c2	2	25	f	\N	\N
31117eb0-e6e4-41d9-90d3-accd1e690a1a	\N	\N	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	ec5ae1d7-e427-4c44-89a1-3a5437de38c2	2	30	t	d401e8b0-bdb4-4222-95a9-ceaca561735a	\N
563e6da5-1653-470e-a1a1-2e8c4ca72c43	\N	auth-username-password-form	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	d401e8b0-bdb4-4222-95a9-ceaca561735a	0	10	f	\N	\N
ee2a4f6b-a681-450c-b9d6-0700a3fa6ba1	\N	\N	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	d401e8b0-bdb4-4222-95a9-ceaca561735a	1	20	t	f1e79272-dd92-40df-a832-acf828e273c3	\N
c46deba2-8720-4cca-94a7-738e2a8eef0a	\N	conditional-user-configured	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	f1e79272-dd92-40df-a832-acf828e273c3	0	10	f	\N	\N
e8ea90a3-ef7e-4e33-a7db-188598ff71d8	\N	conditional-credential	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	f1e79272-dd92-40df-a832-acf828e273c3	0	20	f	\N	2125f3ba-00fa-4698-bf90-f6c03a0ae6ca
c28027ad-636d-4abd-8415-ad54618bf5bc	\N	auth-otp-form	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	f1e79272-dd92-40df-a832-acf828e273c3	2	30	f	\N	\N
7e014e91-68b2-4a71-bf52-20347ccf5de7	\N	webauthn-authenticator	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	f1e79272-dd92-40df-a832-acf828e273c3	3	40	f	\N	\N
90097250-e3f7-4b92-8bb4-1e697b202ad7	\N	auth-recovery-authn-code-form	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	f1e79272-dd92-40df-a832-acf828e273c3	3	50	f	\N	\N
940eba6a-eda4-43ca-a8d7-b2a07d7d0769	\N	\N	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	ec5ae1d7-e427-4c44-89a1-3a5437de38c2	2	26	t	966aaff0-f914-4f72-bf56-35a00b8f21ff	\N
986feab8-cf84-4398-a3f5-8e0bd7af9f33	\N	\N	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	966aaff0-f914-4f72-bf56-35a00b8f21ff	1	10	t	db0bd04e-bc5f-4dd5-8a67-04f742b88760	\N
75dca18a-64f5-4853-984e-b8b287d25afd	\N	conditional-user-configured	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	db0bd04e-bc5f-4dd5-8a67-04f742b88760	0	10	f	\N	\N
df41d10e-0e89-4634-a507-c4ea6936fafe	\N	organization	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	db0bd04e-bc5f-4dd5-8a67-04f742b88760	2	20	f	\N	\N
92c245c4-e35b-45ea-a3b9-4aff25b556e3	\N	direct-grant-validate-username	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	82d84efa-4d5b-41a9-b3c6-3e358883d5e0	0	10	f	\N	\N
123016c5-ff8a-4511-b2f1-b7f819eebab7	\N	direct-grant-validate-password	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	82d84efa-4d5b-41a9-b3c6-3e358883d5e0	0	20	f	\N	\N
2e7e1bd4-80f0-4843-a739-0f7328f68112	\N	\N	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	82d84efa-4d5b-41a9-b3c6-3e358883d5e0	1	30	t	8bef7c05-495b-4aaa-84ed-925b8d844990	\N
29623e7d-a0aa-4664-a0af-05974f4a4456	\N	conditional-user-configured	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	8bef7c05-495b-4aaa-84ed-925b8d844990	0	10	f	\N	\N
e57b6877-e3c1-45d6-b763-f4b77c978813	\N	direct-grant-validate-otp	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	8bef7c05-495b-4aaa-84ed-925b8d844990	0	20	f	\N	\N
2b0787b8-900b-4d8d-b862-867c1c207ce5	\N	registration-page-form	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	b665bbe0-1944-4633-8331-d93911cce564	0	10	t	9566c5ea-22ba-4f6f-b0c6-d44caa9954dc	\N
50fb585d-e624-4757-a1b5-16c629c482a0	\N	registration-user-creation	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	9566c5ea-22ba-4f6f-b0c6-d44caa9954dc	0	20	f	\N	\N
cf0324c2-fc18-444c-a7ff-8573d59085b7	\N	registration-password-action	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	9566c5ea-22ba-4f6f-b0c6-d44caa9954dc	0	50	f	\N	\N
42b86115-9979-4953-950a-266464c8a662	\N	registration-recaptcha-action	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	9566c5ea-22ba-4f6f-b0c6-d44caa9954dc	3	60	f	\N	\N
acc49a2c-72dc-49ef-9c88-7e1cc6fc26a9	\N	registration-terms-and-conditions	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	9566c5ea-22ba-4f6f-b0c6-d44caa9954dc	3	70	f	\N	\N
9bf2e7e2-6401-492d-b32f-64a46690c7b7	\N	reset-credentials-choose-user	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	00072729-f711-4922-827e-a8d4a9513fd0	0	10	f	\N	\N
91f45ab3-2420-4a64-8bb4-bc414558122d	\N	reset-credential-email	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	00072729-f711-4922-827e-a8d4a9513fd0	0	20	f	\N	\N
18ecad84-b78d-49ff-82a9-00babdfe05dc	\N	reset-password	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	00072729-f711-4922-827e-a8d4a9513fd0	0	30	f	\N	\N
0459a75c-7cf3-49c4-9fb5-af6849c95aee	\N	\N	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	00072729-f711-4922-827e-a8d4a9513fd0	1	40	t	3f8bb701-e1b6-46c9-8652-b0a0d101c54c	\N
ad46c6b2-7bdf-4283-9c32-3005b84fca09	\N	conditional-user-configured	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	3f8bb701-e1b6-46c9-8652-b0a0d101c54c	0	10	f	\N	\N
392a1fac-7371-4e38-af3e-007385c6383b	\N	reset-otp	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	3f8bb701-e1b6-46c9-8652-b0a0d101c54c	0	20	f	\N	\N
77f49270-6e71-427b-92bd-3d9b183e9eb3	\N	client-secret	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	68bc5226-e09e-46ec-891c-33b5752a8e8a	2	10	f	\N	\N
80e0e7fc-bafe-4fb6-811d-789d92908040	\N	client-jwt	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	68bc5226-e09e-46ec-891c-33b5752a8e8a	2	20	f	\N	\N
422b6cda-7849-4727-97f4-053e5e05619e	\N	client-secret-jwt	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	68bc5226-e09e-46ec-891c-33b5752a8e8a	2	30	f	\N	\N
cbe6ce4d-37b8-49cb-b280-52b66ea22d8d	\N	client-x509	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	68bc5226-e09e-46ec-891c-33b5752a8e8a	2	40	f	\N	\N
4e26afcd-12a8-42a2-a500-94ac39089fc5	\N	federated-jwt	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	68bc5226-e09e-46ec-891c-33b5752a8e8a	2	50	f	\N	\N
e85831cf-0418-41f1-b118-38ef007a61e1	\N	idp-review-profile	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	0028e96b-9167-4f91-b028-241632382b45	0	10	f	\N	389bd788-9a47-48d3-8490-e2dac1382272
c9c81c33-ad01-46be-b3ea-2c456ec43b52	\N	\N	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	0028e96b-9167-4f91-b028-241632382b45	0	20	t	bc670158-cff1-4c2f-9897-2006a01a356b	\N
cb1293a0-97b0-48e2-8dfb-23319c492ef2	\N	idp-create-user-if-unique	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	bc670158-cff1-4c2f-9897-2006a01a356b	2	10	f	\N	77f46c51-33cd-4fb4-ba62-9a505b335c3b
d43096c9-dcd5-49ed-b7e6-9d5ac32db0b8	\N	\N	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	bc670158-cff1-4c2f-9897-2006a01a356b	2	20	t	71b0b5d9-84ef-4c91-9491-f572f55fcc12	\N
d82fb63f-ce45-42e0-ae8b-1a24e460c624	\N	idp-confirm-link	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	71b0b5d9-84ef-4c91-9491-f572f55fcc12	0	10	f	\N	\N
bffbd2d0-71fb-4d5f-8106-3bea05fc1591	\N	\N	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	71b0b5d9-84ef-4c91-9491-f572f55fcc12	0	20	t	a895cc65-e78c-47fa-b638-f96758919b2f	\N
cfd5d95e-5117-47ea-b134-6dba4d8fbfb8	\N	idp-email-verification	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	a895cc65-e78c-47fa-b638-f96758919b2f	2	10	f	\N	\N
d08a32f7-f01b-4bcc-89ef-98aafa0719bf	\N	\N	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	a895cc65-e78c-47fa-b638-f96758919b2f	2	20	t	e3001f22-0911-4ec4-a2f2-176b53c5d38c	\N
0a459e26-0041-46de-a066-9d9f0ff02b3b	\N	idp-username-password-form	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	e3001f22-0911-4ec4-a2f2-176b53c5d38c	0	10	f	\N	\N
d702eb8f-2a0d-491d-8611-1211003dfc20	\N	\N	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	e3001f22-0911-4ec4-a2f2-176b53c5d38c	1	20	t	5572f7a7-a0f4-47c7-9286-8ee7c43b6c09	\N
f6d2c728-960f-45e3-a3b6-968cf21ef8ee	\N	conditional-user-configured	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	5572f7a7-a0f4-47c7-9286-8ee7c43b6c09	0	10	f	\N	\N
0f49616c-fa01-42e1-8301-dbd28e155ff4	\N	conditional-credential	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	5572f7a7-a0f4-47c7-9286-8ee7c43b6c09	0	20	f	\N	a979072e-c209-44c2-9294-fedfa6c99788
eb6aff1e-5d3d-4d3c-b7ab-3c739ca7114d	\N	auth-otp-form	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	5572f7a7-a0f4-47c7-9286-8ee7c43b6c09	2	30	f	\N	\N
ae2d5e4c-350f-4d6b-8220-5637111a4b92	\N	webauthn-authenticator	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	5572f7a7-a0f4-47c7-9286-8ee7c43b6c09	3	40	f	\N	\N
8fe5e8bb-d888-4a98-a853-b46ecd2036d4	\N	auth-recovery-authn-code-form	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	5572f7a7-a0f4-47c7-9286-8ee7c43b6c09	3	50	f	\N	\N
fcf4a915-6c1e-45ab-81bd-84d8a8280ccc	\N	\N	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	0028e96b-9167-4f91-b028-241632382b45	1	60	t	bd7ea7a5-6df9-4d3c-a1be-34e17d0d5372	\N
ed61db00-0f19-45ee-b625-3bbb5f43553a	\N	conditional-user-configured	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	bd7ea7a5-6df9-4d3c-a1be-34e17d0d5372	0	10	f	\N	\N
5c1a5193-dc23-4f99-8591-946bdcca15bf	\N	idp-add-organization-member	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	bd7ea7a5-6df9-4d3c-a1be-34e17d0d5372	0	20	f	\N	\N
18e5e477-1af4-44c4-b2bc-26554f1c6e0b	\N	http-basic-authenticator	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	09c9af94-42da-4afe-9623-a455a874c74a	0	10	f	\N	\N
d1ff5647-2c58-45c0-94e0-27a271142096	\N	docker-http-basic-authenticator	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	85881d53-d374-4d8b-8711-c2bdbd5345a3	0	10	f	\N	\N
\.


--
-- Data for Name: authentication_flow; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.authentication_flow (id, alias, description, realm_id, provider_id, top_level, built_in) FROM stdin;
889b5e16-e68f-47b8-ae11-ac59da4bebf8	browser	Browser based authentication	4d0f72ca-22f7-4629-8072-19b75e031b32	basic-flow	t	t
8b822df9-ef80-490c-9c5b-6fedba0731ba	forms	Username, password, otp and other auth forms.	4d0f72ca-22f7-4629-8072-19b75e031b32	basic-flow	f	t
ce2be311-0aa3-4e1a-967a-09090cd65d5d	Browser - Conditional 2FA	Flow to determine if any 2FA is required for the authentication	4d0f72ca-22f7-4629-8072-19b75e031b32	basic-flow	f	t
e6130b65-d49d-4795-9cdb-03f191038166	direct grant	OpenID Connect Resource Owner Grant	4d0f72ca-22f7-4629-8072-19b75e031b32	basic-flow	t	t
becb1320-6981-45fe-b506-58999d7f8961	Direct Grant - Conditional OTP	Flow to determine if the OTP is required for the authentication	4d0f72ca-22f7-4629-8072-19b75e031b32	basic-flow	f	t
c5634811-e948-4718-a862-f3fed28bc6fd	registration	Registration flow	4d0f72ca-22f7-4629-8072-19b75e031b32	basic-flow	t	t
657c213e-d596-487d-9f8a-baaeb189cb8c	registration form	Registration form	4d0f72ca-22f7-4629-8072-19b75e031b32	form-flow	f	t
4aa79305-39fe-4f91-a30d-029c4ede6981	reset credentials	Reset credentials for a user if they forgot their password or something	4d0f72ca-22f7-4629-8072-19b75e031b32	basic-flow	t	t
2998b4da-2ce8-40e1-aab9-d72a5f2a2c7b	Reset - Conditional OTP	Flow to determine if the OTP should be reset or not. Set to REQUIRED to force.	4d0f72ca-22f7-4629-8072-19b75e031b32	basic-flow	f	t
6b282ed2-f651-491e-a1a9-e18ebe9d730a	clients	Base authentication for clients	4d0f72ca-22f7-4629-8072-19b75e031b32	client-flow	t	t
f64bd5f2-b355-4bb2-9b4d-87805bb29af3	first broker login	Actions taken after first broker login with identity provider account, which is not yet linked to any Keycloak account	4d0f72ca-22f7-4629-8072-19b75e031b32	basic-flow	t	t
07d540aa-f9fe-4752-8807-bbe924d73a3c	User creation or linking	Flow for the existing/non-existing user alternatives	4d0f72ca-22f7-4629-8072-19b75e031b32	basic-flow	f	t
7d36cffb-1069-45fb-ae33-ede6d48d7dbb	Handle Existing Account	Handle what to do if there is existing account with same email/username like authenticated identity provider	4d0f72ca-22f7-4629-8072-19b75e031b32	basic-flow	f	t
f5276f5f-f7f3-46e9-b3a7-e1d6755a47c4	Account verification options	Method with which to verity the existing account	4d0f72ca-22f7-4629-8072-19b75e031b32	basic-flow	f	t
cc4fbc16-361a-4dc0-923c-af627420bfa1	Verify Existing Account by Re-authentication	Reauthentication of existing account	4d0f72ca-22f7-4629-8072-19b75e031b32	basic-flow	f	t
65c2e2df-a3e4-4847-817f-74b2f8ae10e7	First broker login - Conditional 2FA	Flow to determine if any 2FA is required for the authentication	4d0f72ca-22f7-4629-8072-19b75e031b32	basic-flow	f	t
3e448913-ee64-452e-bf5a-1ead8e3369d2	saml ecp	SAML ECP Profile Authentication Flow	4d0f72ca-22f7-4629-8072-19b75e031b32	basic-flow	t	t
938a411b-fefe-4067-9366-b1edb7ee4a2a	docker auth	Used by Docker clients to authenticate against the IDP	4d0f72ca-22f7-4629-8072-19b75e031b32	basic-flow	t	t
ec5ae1d7-e427-4c44-89a1-3a5437de38c2	browser	Browser based authentication	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	basic-flow	t	t
d401e8b0-bdb4-4222-95a9-ceaca561735a	forms	Username, password, otp and other auth forms.	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	basic-flow	f	t
f1e79272-dd92-40df-a832-acf828e273c3	Browser - Conditional 2FA	Flow to determine if any 2FA is required for the authentication	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	basic-flow	f	t
966aaff0-f914-4f72-bf56-35a00b8f21ff	Organization	\N	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	basic-flow	f	t
db0bd04e-bc5f-4dd5-8a67-04f742b88760	Browser - Conditional Organization	Flow to determine if the organization identity-first login is to be used	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	basic-flow	f	t
82d84efa-4d5b-41a9-b3c6-3e358883d5e0	direct grant	OpenID Connect Resource Owner Grant	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	basic-flow	t	t
8bef7c05-495b-4aaa-84ed-925b8d844990	Direct Grant - Conditional OTP	Flow to determine if the OTP is required for the authentication	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	basic-flow	f	t
b665bbe0-1944-4633-8331-d93911cce564	registration	Registration flow	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	basic-flow	t	t
9566c5ea-22ba-4f6f-b0c6-d44caa9954dc	registration form	Registration form	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	form-flow	f	t
00072729-f711-4922-827e-a8d4a9513fd0	reset credentials	Reset credentials for a user if they forgot their password or something	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	basic-flow	t	t
3f8bb701-e1b6-46c9-8652-b0a0d101c54c	Reset - Conditional OTP	Flow to determine if the OTP should be reset or not. Set to REQUIRED to force.	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	basic-flow	f	t
68bc5226-e09e-46ec-891c-33b5752a8e8a	clients	Base authentication for clients	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	client-flow	t	t
0028e96b-9167-4f91-b028-241632382b45	first broker login	Actions taken after first broker login with identity provider account, which is not yet linked to any Keycloak account	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	basic-flow	t	t
bc670158-cff1-4c2f-9897-2006a01a356b	User creation or linking	Flow for the existing/non-existing user alternatives	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	basic-flow	f	t
71b0b5d9-84ef-4c91-9491-f572f55fcc12	Handle Existing Account	Handle what to do if there is existing account with same email/username like authenticated identity provider	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	basic-flow	f	t
a895cc65-e78c-47fa-b638-f96758919b2f	Account verification options	Method with which to verity the existing account	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	basic-flow	f	t
e3001f22-0911-4ec4-a2f2-176b53c5d38c	Verify Existing Account by Re-authentication	Reauthentication of existing account	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	basic-flow	f	t
5572f7a7-a0f4-47c7-9286-8ee7c43b6c09	First broker login - Conditional 2FA	Flow to determine if any 2FA is required for the authentication	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	basic-flow	f	t
bd7ea7a5-6df9-4d3c-a1be-34e17d0d5372	First Broker Login - Conditional Organization	Flow to determine if the authenticator that adds organization members is to be used	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	basic-flow	f	t
09c9af94-42da-4afe-9623-a455a874c74a	saml ecp	SAML ECP Profile Authentication Flow	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	basic-flow	t	t
85881d53-d374-4d8b-8711-c2bdbd5345a3	docker auth	Used by Docker clients to authenticate against the IDP	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	basic-flow	t	t
\.


--
-- Data for Name: authenticator_config; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.authenticator_config (id, alias, realm_id) FROM stdin;
4a7374b9-a63a-4bc2-a656-886e787ce004	browser-conditional-credential	4d0f72ca-22f7-4629-8072-19b75e031b32
b31d0a30-e8b1-4b6a-a655-e65c7b2f75d2	review profile config	4d0f72ca-22f7-4629-8072-19b75e031b32
7fc3f29f-8527-462a-bb39-c0ea0532b765	create unique user config	4d0f72ca-22f7-4629-8072-19b75e031b32
8cfcc765-30d6-45bd-9965-5b166271c133	first-broker-login-conditional-credential	4d0f72ca-22f7-4629-8072-19b75e031b32
2125f3ba-00fa-4698-bf90-f6c03a0ae6ca	browser-conditional-credential	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a
389bd788-9a47-48d3-8490-e2dac1382272	review profile config	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a
77f46c51-33cd-4fb4-ba62-9a505b335c3b	create unique user config	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a
a979072e-c209-44c2-9294-fedfa6c99788	first-broker-login-conditional-credential	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a
\.


--
-- Data for Name: authenticator_config_entry; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.authenticator_config_entry (authenticator_id, value, name) FROM stdin;
4a7374b9-a63a-4bc2-a656-886e787ce004	webauthn-passwordless	credentials
7fc3f29f-8527-462a-bb39-c0ea0532b765	false	require.password.update.after.registration
8cfcc765-30d6-45bd-9965-5b166271c133	webauthn-passwordless	credentials
b31d0a30-e8b1-4b6a-a655-e65c7b2f75d2	missing	update.profile.on.first.login
2125f3ba-00fa-4698-bf90-f6c03a0ae6ca	webauthn-passwordless	credentials
389bd788-9a47-48d3-8490-e2dac1382272	missing	update.profile.on.first.login
77f46c51-33cd-4fb4-ba62-9a505b335c3b	false	require.password.update.after.registration
a979072e-c209-44c2-9294-fedfa6c99788	webauthn-passwordless	credentials
\.


--
-- Data for Name: broker_link; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.broker_link (identity_provider, storage_provider_id, realm_id, broker_user_id, broker_username, token, user_id) FROM stdin;
\.


--
-- Data for Name: client; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.client (id, enabled, full_scope_allowed, client_id, not_before, public_client, secret, base_url, bearer_only, management_url, surrogate_auth_required, realm_id, protocol, node_rereg_timeout, frontchannel_logout, consent_required, name, service_accounts_enabled, client_authenticator_type, root_url, description, registration_token, standard_flow_enabled, implicit_flow_enabled, direct_access_grants_enabled, always_display_in_console) FROM stdin;
baf52920-6502-4bac-8a7f-07f0eca01bfb	t	f	master-realm	0	f	\N	\N	t	\N	f	4d0f72ca-22f7-4629-8072-19b75e031b32	\N	0	f	f	master Realm	f	client-secret	\N	\N	\N	t	f	f	f
46844015-afaa-4a34-b167-372e97c64854	t	f	account	0	t	\N	/realms/master/account/	f	\N	f	4d0f72ca-22f7-4629-8072-19b75e031b32	openid-connect	0	f	f	${client_account}	f	client-secret	${authBaseUrl}	\N	\N	t	f	f	f
2fc5a99d-73dd-4037-a9b4-483abbb21025	t	f	account-console	0	t	\N	/realms/master/account/	f	\N	f	4d0f72ca-22f7-4629-8072-19b75e031b32	openid-connect	0	f	f	${client_account-console}	f	client-secret	${authBaseUrl}	\N	\N	t	f	f	f
7f629080-1afa-4c68-a96f-95b425985b11	t	f	broker	0	f	\N	\N	t	\N	f	4d0f72ca-22f7-4629-8072-19b75e031b32	openid-connect	0	f	f	${client_broker}	f	client-secret	\N	\N	\N	t	f	f	f
3bc10d46-f019-4520-867f-a08bd65d35fc	t	t	security-admin-console	0	t	\N	/admin/master/console/	f	\N	f	4d0f72ca-22f7-4629-8072-19b75e031b32	openid-connect	0	f	f	${client_security-admin-console}	f	client-secret	${authAdminUrl}	\N	\N	t	f	f	f
4abcccef-c886-4602-afb9-de5385d6d6f8	t	t	admin-cli	0	t	\N	\N	f	\N	f	4d0f72ca-22f7-4629-8072-19b75e031b32	openid-connect	0	f	f	${client_admin-cli}	f	client-secret	\N	\N	\N	f	f	t	f
3bacaa5d-8396-4880-a518-57921bd5c427	t	f	metamapa-realm	0	f	\N	\N	t	\N	f	4d0f72ca-22f7-4629-8072-19b75e031b32	\N	0	f	f	metamapa Realm	f	client-secret	\N	\N	\N	t	f	f	f
78239338-edf4-48a1-8588-4b24755a42da	t	f	realm-management	0	f	\N	\N	t	\N	f	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	openid-connect	0	f	f	${client_realm-management}	f	client-secret	\N	\N	\N	t	f	f	f
15d81b0f-9e39-4efa-922b-e92cda71445b	t	f	account	0	t	\N	/realms/metamapa/account/	f	\N	f	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	openid-connect	0	f	f	${client_account}	f	client-secret	${authBaseUrl}	\N	\N	t	f	f	f
0b77f33f-e3a6-4af8-8ee0-bcc58aed148c	t	f	account-console	0	t	\N	/realms/metamapa/account/	f	\N	f	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	openid-connect	0	f	f	${client_account-console}	f	client-secret	${authBaseUrl}	\N	\N	t	f	f	f
bd878ecf-e199-4ade-8d65-59d06336e887	t	f	broker	0	f	\N	\N	t	\N	f	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	openid-connect	0	f	f	${client_broker}	f	client-secret	\N	\N	\N	t	f	f	f
d8c9aba6-f739-47ab-ad8d-1eade4d9c355	t	t	security-admin-console	0	t	\N	/admin/metamapa/console/	f	\N	f	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	openid-connect	0	f	f	${client_security-admin-console}	f	client-secret	${authAdminUrl}	\N	\N	t	f	f	f
41cff4cd-f0eb-43da-86ca-afd1eba63c87	t	t	admin-cli	0	t	\N	\N	f	\N	f	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	openid-connect	0	f	f	${client_admin-cli}	f	client-secret	\N	\N	\N	f	f	t	f
5a3aacb6-d697-4661-99bd-0587d2820ca3	t	t	metamapa-dev	0	t	\N	https://cliente-dev.metamapa.com	f	https://cliente-dev.metamapa.com	f	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	openid-connect	-1	t	f	Metamapa DEV	f	client-secret	https://cliente-dev.metamapa.com		\N	t	f	f	f
\.


--
-- Data for Name: client_attributes; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.client_attributes (client_id, name, value) FROM stdin;
46844015-afaa-4a34-b167-372e97c64854	post.logout.redirect.uris	+
2fc5a99d-73dd-4037-a9b4-483abbb21025	post.logout.redirect.uris	+
2fc5a99d-73dd-4037-a9b4-483abbb21025	pkce.code.challenge.method	S256
3bc10d46-f019-4520-867f-a08bd65d35fc	post.logout.redirect.uris	+
3bc10d46-f019-4520-867f-a08bd65d35fc	pkce.code.challenge.method	S256
3bc10d46-f019-4520-867f-a08bd65d35fc	client.use.lightweight.access.token.enabled	true
4abcccef-c886-4602-afb9-de5385d6d6f8	client.use.lightweight.access.token.enabled	true
15d81b0f-9e39-4efa-922b-e92cda71445b	post.logout.redirect.uris	+
0b77f33f-e3a6-4af8-8ee0-bcc58aed148c	post.logout.redirect.uris	+
0b77f33f-e3a6-4af8-8ee0-bcc58aed148c	pkce.code.challenge.method	S256
d8c9aba6-f739-47ab-ad8d-1eade4d9c355	post.logout.redirect.uris	+
d8c9aba6-f739-47ab-ad8d-1eade4d9c355	pkce.code.challenge.method	S256
d8c9aba6-f739-47ab-ad8d-1eade4d9c355	client.use.lightweight.access.token.enabled	true
41cff4cd-f0eb-43da-86ca-afd1eba63c87	client.use.lightweight.access.token.enabled	true
5a3aacb6-d697-4661-99bd-0587d2820ca3	client.secret.creation.time	1763254063
5a3aacb6-d697-4661-99bd-0587d2820ca3	standard.token.exchange.enabled	false
5a3aacb6-d697-4661-99bd-0587d2820ca3	oauth2.device.authorization.grant.enabled	false
5a3aacb6-d697-4661-99bd-0587d2820ca3	oidc.ciba.grant.enabled	false
5a3aacb6-d697-4661-99bd-0587d2820ca3	dpop.bound.access.tokens	false
5a3aacb6-d697-4661-99bd-0587d2820ca3	post.logout.redirect.uris	https://cliente-dev.metamapa.com/*
5a3aacb6-d697-4661-99bd-0587d2820ca3	backchannel.logout.session.required	true
5a3aacb6-d697-4661-99bd-0587d2820ca3	backchannel.logout.revoke.offline.tokens	false
5a3aacb6-d697-4661-99bd-0587d2820ca3	realm_client	false
5a3aacb6-d697-4661-99bd-0587d2820ca3	display.on.consent.screen	false
5a3aacb6-d697-4661-99bd-0587d2820ca3	frontchannel.logout.session.required	true
5a3aacb6-d697-4661-99bd-0587d2820ca3	use.jwks.url	false
5a3aacb6-d697-4661-99bd-0587d2820ca3	access.token.header.type.rfc9068	false
5a3aacb6-d697-4661-99bd-0587d2820ca3	id.token.as.detached.signature	false
5a3aacb6-d697-4661-99bd-0587d2820ca3	request.object.signature.alg	any
5a3aacb6-d697-4661-99bd-0587d2820ca3	request.object.encryption.alg	any
5a3aacb6-d697-4661-99bd-0587d2820ca3	request.object.encryption.enc	any
5a3aacb6-d697-4661-99bd-0587d2820ca3	request.object.required	not required
5a3aacb6-d697-4661-99bd-0587d2820ca3	use.refresh.tokens	true
5a3aacb6-d697-4661-99bd-0587d2820ca3	client_credentials.use_refresh_token	false
5a3aacb6-d697-4661-99bd-0587d2820ca3	token.response.type.bearer.lower-case	false
5a3aacb6-d697-4661-99bd-0587d2820ca3	tls.client.certificate.bound.access.tokens	false
5a3aacb6-d697-4661-99bd-0587d2820ca3	require.pushed.authorization.requests	false
5a3aacb6-d697-4661-99bd-0587d2820ca3	client.use.lightweight.access.token.enabled	false
5a3aacb6-d697-4661-99bd-0587d2820ca3	client.introspection.response.allow.jwt.claim.enabled	false
5a3aacb6-d697-4661-99bd-0587d2820ca3	acr.loa.map	{}
\.


--
-- Data for Name: client_auth_flow_bindings; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.client_auth_flow_bindings (client_id, flow_id, binding_name) FROM stdin;
\.


--
-- Data for Name: client_initial_access; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.client_initial_access (id, realm_id, "timestamp", expiration, count, remaining_count) FROM stdin;
\.


--
-- Data for Name: client_node_registrations; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.client_node_registrations (client_id, value, name) FROM stdin;
\.


--
-- Data for Name: client_scope; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.client_scope (id, name, realm_id, description, protocol) FROM stdin;
38e0337c-7fbd-42d5-9429-f0c812309683	offline_access	4d0f72ca-22f7-4629-8072-19b75e031b32	OpenID Connect built-in scope: offline_access	openid-connect
ba5dbb6e-da30-4eb2-910b-023a3157183f	role_list	4d0f72ca-22f7-4629-8072-19b75e031b32	SAML role list	saml
baedf875-0425-42d0-a6c4-09c09f2cbe67	saml_organization	4d0f72ca-22f7-4629-8072-19b75e031b32	Organization Membership	saml
3320d469-466a-492f-8a0c-c0ecda16e99d	profile	4d0f72ca-22f7-4629-8072-19b75e031b32	OpenID Connect built-in scope: profile	openid-connect
a20c2762-8a2c-40bd-b3bc-dd698b08b502	email	4d0f72ca-22f7-4629-8072-19b75e031b32	OpenID Connect built-in scope: email	openid-connect
c3b840a0-356b-48cc-a0dc-fc230f7b88f7	address	4d0f72ca-22f7-4629-8072-19b75e031b32	OpenID Connect built-in scope: address	openid-connect
d9a7b902-b808-4392-b8ee-02d808c29131	phone	4d0f72ca-22f7-4629-8072-19b75e031b32	OpenID Connect built-in scope: phone	openid-connect
f62e00f6-92f6-4f5c-b96c-0f5e6b49cb40	roles	4d0f72ca-22f7-4629-8072-19b75e031b32	OpenID Connect scope for add user roles to the access token	openid-connect
155f0dc3-d7be-46fe-a617-37e9b5f131f5	web-origins	4d0f72ca-22f7-4629-8072-19b75e031b32	OpenID Connect scope for add allowed web origins to the access token	openid-connect
e8a5e75d-d1f9-442c-a730-d724c045a960	microprofile-jwt	4d0f72ca-22f7-4629-8072-19b75e031b32	Microprofile - JWT built-in scope	openid-connect
8f41459e-67f3-4923-af3f-794cf4f1a3ae	acr	4d0f72ca-22f7-4629-8072-19b75e031b32	OpenID Connect scope for add acr (authentication context class reference) to the token	openid-connect
70f5cc5e-8eb6-4634-b9a7-6e2c95e69910	basic	4d0f72ca-22f7-4629-8072-19b75e031b32	OpenID Connect scope for add all basic claims to the token	openid-connect
7d5d0d28-4557-4f7c-ba84-94f69714fae3	service_account	4d0f72ca-22f7-4629-8072-19b75e031b32	Specific scope for a client enabled for service accounts	openid-connect
46db9fb7-d546-4a87-8da6-a9ebddca826f	organization	4d0f72ca-22f7-4629-8072-19b75e031b32	Additional claims about the organization a subject belongs to	openid-connect
1bf24b28-f28f-4f75-be4e-253041d7b032	offline_access	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	OpenID Connect built-in scope: offline_access	openid-connect
b0b513b4-a7cf-4202-9dd3-7c3b29e4d863	role_list	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	SAML role list	saml
1634f64a-15ff-4411-88d5-78c391434636	saml_organization	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	Organization Membership	saml
e83c6417-8bb0-4e92-aff1-609e2023be96	profile	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	OpenID Connect built-in scope: profile	openid-connect
aa17a4a5-99eb-445d-92bf-d3506a1f3803	email	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	OpenID Connect built-in scope: email	openid-connect
33245472-eafd-4629-ade0-782a8359552a	address	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	OpenID Connect built-in scope: address	openid-connect
41ac740e-e42d-4b67-8307-0eee77f19d2a	phone	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	OpenID Connect built-in scope: phone	openid-connect
b7c90fb7-8ce5-444d-9d0b-20cfad4f55e2	roles	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	OpenID Connect scope for add user roles to the access token	openid-connect
a21b9e20-0fab-46e8-b2ff-2b3006dced97	web-origins	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	OpenID Connect scope for add allowed web origins to the access token	openid-connect
8d4207f9-6418-4742-b7c8-49a4a5f02be0	microprofile-jwt	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	Microprofile - JWT built-in scope	openid-connect
e1233098-3105-4b2e-a321-357996d4d01d	acr	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	OpenID Connect scope for add acr (authentication context class reference) to the token	openid-connect
c5fbedfe-1036-49b9-9017-090204e4b37e	basic	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	OpenID Connect scope for add all basic claims to the token	openid-connect
2ea57a0c-1432-42e4-b834-908ea19fc8a2	service_account	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	Specific scope for a client enabled for service accounts	openid-connect
4f233f94-1cb8-4c86-8333-3fbc412ddf19	organization	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	Additional claims about the organization a subject belongs to	openid-connect
\.


--
-- Data for Name: client_scope_attributes; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.client_scope_attributes (scope_id, value, name) FROM stdin;
38e0337c-7fbd-42d5-9429-f0c812309683	true	display.on.consent.screen
38e0337c-7fbd-42d5-9429-f0c812309683	${offlineAccessScopeConsentText}	consent.screen.text
ba5dbb6e-da30-4eb2-910b-023a3157183f	true	display.on.consent.screen
ba5dbb6e-da30-4eb2-910b-023a3157183f	${samlRoleListScopeConsentText}	consent.screen.text
baedf875-0425-42d0-a6c4-09c09f2cbe67	false	display.on.consent.screen
3320d469-466a-492f-8a0c-c0ecda16e99d	true	display.on.consent.screen
3320d469-466a-492f-8a0c-c0ecda16e99d	${profileScopeConsentText}	consent.screen.text
3320d469-466a-492f-8a0c-c0ecda16e99d	true	include.in.token.scope
a20c2762-8a2c-40bd-b3bc-dd698b08b502	true	display.on.consent.screen
a20c2762-8a2c-40bd-b3bc-dd698b08b502	${emailScopeConsentText}	consent.screen.text
a20c2762-8a2c-40bd-b3bc-dd698b08b502	true	include.in.token.scope
c3b840a0-356b-48cc-a0dc-fc230f7b88f7	true	display.on.consent.screen
c3b840a0-356b-48cc-a0dc-fc230f7b88f7	${addressScopeConsentText}	consent.screen.text
c3b840a0-356b-48cc-a0dc-fc230f7b88f7	true	include.in.token.scope
d9a7b902-b808-4392-b8ee-02d808c29131	true	display.on.consent.screen
d9a7b902-b808-4392-b8ee-02d808c29131	${phoneScopeConsentText}	consent.screen.text
d9a7b902-b808-4392-b8ee-02d808c29131	true	include.in.token.scope
f62e00f6-92f6-4f5c-b96c-0f5e6b49cb40	true	display.on.consent.screen
f62e00f6-92f6-4f5c-b96c-0f5e6b49cb40	${rolesScopeConsentText}	consent.screen.text
f62e00f6-92f6-4f5c-b96c-0f5e6b49cb40	false	include.in.token.scope
155f0dc3-d7be-46fe-a617-37e9b5f131f5	false	display.on.consent.screen
155f0dc3-d7be-46fe-a617-37e9b5f131f5		consent.screen.text
155f0dc3-d7be-46fe-a617-37e9b5f131f5	false	include.in.token.scope
e8a5e75d-d1f9-442c-a730-d724c045a960	false	display.on.consent.screen
e8a5e75d-d1f9-442c-a730-d724c045a960	true	include.in.token.scope
8f41459e-67f3-4923-af3f-794cf4f1a3ae	false	display.on.consent.screen
8f41459e-67f3-4923-af3f-794cf4f1a3ae	false	include.in.token.scope
70f5cc5e-8eb6-4634-b9a7-6e2c95e69910	false	display.on.consent.screen
70f5cc5e-8eb6-4634-b9a7-6e2c95e69910	false	include.in.token.scope
7d5d0d28-4557-4f7c-ba84-94f69714fae3	false	display.on.consent.screen
7d5d0d28-4557-4f7c-ba84-94f69714fae3	false	include.in.token.scope
46db9fb7-d546-4a87-8da6-a9ebddca826f	true	display.on.consent.screen
46db9fb7-d546-4a87-8da6-a9ebddca826f	${organizationScopeConsentText}	consent.screen.text
46db9fb7-d546-4a87-8da6-a9ebddca826f	true	include.in.token.scope
1bf24b28-f28f-4f75-be4e-253041d7b032	true	display.on.consent.screen
1bf24b28-f28f-4f75-be4e-253041d7b032	${offlineAccessScopeConsentText}	consent.screen.text
b0b513b4-a7cf-4202-9dd3-7c3b29e4d863	true	display.on.consent.screen
b0b513b4-a7cf-4202-9dd3-7c3b29e4d863	${samlRoleListScopeConsentText}	consent.screen.text
1634f64a-15ff-4411-88d5-78c391434636	false	display.on.consent.screen
e83c6417-8bb0-4e92-aff1-609e2023be96	true	display.on.consent.screen
e83c6417-8bb0-4e92-aff1-609e2023be96	${profileScopeConsentText}	consent.screen.text
e83c6417-8bb0-4e92-aff1-609e2023be96	true	include.in.token.scope
aa17a4a5-99eb-445d-92bf-d3506a1f3803	true	display.on.consent.screen
aa17a4a5-99eb-445d-92bf-d3506a1f3803	${emailScopeConsentText}	consent.screen.text
aa17a4a5-99eb-445d-92bf-d3506a1f3803	true	include.in.token.scope
33245472-eafd-4629-ade0-782a8359552a	true	display.on.consent.screen
33245472-eafd-4629-ade0-782a8359552a	${addressScopeConsentText}	consent.screen.text
33245472-eafd-4629-ade0-782a8359552a	true	include.in.token.scope
41ac740e-e42d-4b67-8307-0eee77f19d2a	true	display.on.consent.screen
41ac740e-e42d-4b67-8307-0eee77f19d2a	${phoneScopeConsentText}	consent.screen.text
41ac740e-e42d-4b67-8307-0eee77f19d2a	true	include.in.token.scope
b7c90fb7-8ce5-444d-9d0b-20cfad4f55e2	true	display.on.consent.screen
b7c90fb7-8ce5-444d-9d0b-20cfad4f55e2	${rolesScopeConsentText}	consent.screen.text
b7c90fb7-8ce5-444d-9d0b-20cfad4f55e2	false	include.in.token.scope
a21b9e20-0fab-46e8-b2ff-2b3006dced97	false	display.on.consent.screen
a21b9e20-0fab-46e8-b2ff-2b3006dced97		consent.screen.text
a21b9e20-0fab-46e8-b2ff-2b3006dced97	false	include.in.token.scope
8d4207f9-6418-4742-b7c8-49a4a5f02be0	false	display.on.consent.screen
8d4207f9-6418-4742-b7c8-49a4a5f02be0	true	include.in.token.scope
e1233098-3105-4b2e-a321-357996d4d01d	false	display.on.consent.screen
e1233098-3105-4b2e-a321-357996d4d01d	false	include.in.token.scope
c5fbedfe-1036-49b9-9017-090204e4b37e	false	display.on.consent.screen
c5fbedfe-1036-49b9-9017-090204e4b37e	false	include.in.token.scope
2ea57a0c-1432-42e4-b834-908ea19fc8a2	false	display.on.consent.screen
2ea57a0c-1432-42e4-b834-908ea19fc8a2	false	include.in.token.scope
4f233f94-1cb8-4c86-8333-3fbc412ddf19	true	display.on.consent.screen
4f233f94-1cb8-4c86-8333-3fbc412ddf19	${organizationScopeConsentText}	consent.screen.text
4f233f94-1cb8-4c86-8333-3fbc412ddf19	true	include.in.token.scope
\.


--
-- Data for Name: client_scope_client; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.client_scope_client (client_id, scope_id, default_scope) FROM stdin;
46844015-afaa-4a34-b167-372e97c64854	8f41459e-67f3-4923-af3f-794cf4f1a3ae	t
46844015-afaa-4a34-b167-372e97c64854	f62e00f6-92f6-4f5c-b96c-0f5e6b49cb40	t
46844015-afaa-4a34-b167-372e97c64854	70f5cc5e-8eb6-4634-b9a7-6e2c95e69910	t
46844015-afaa-4a34-b167-372e97c64854	3320d469-466a-492f-8a0c-c0ecda16e99d	t
46844015-afaa-4a34-b167-372e97c64854	a20c2762-8a2c-40bd-b3bc-dd698b08b502	t
46844015-afaa-4a34-b167-372e97c64854	155f0dc3-d7be-46fe-a617-37e9b5f131f5	t
46844015-afaa-4a34-b167-372e97c64854	38e0337c-7fbd-42d5-9429-f0c812309683	f
46844015-afaa-4a34-b167-372e97c64854	c3b840a0-356b-48cc-a0dc-fc230f7b88f7	f
46844015-afaa-4a34-b167-372e97c64854	d9a7b902-b808-4392-b8ee-02d808c29131	f
46844015-afaa-4a34-b167-372e97c64854	e8a5e75d-d1f9-442c-a730-d724c045a960	f
46844015-afaa-4a34-b167-372e97c64854	46db9fb7-d546-4a87-8da6-a9ebddca826f	f
2fc5a99d-73dd-4037-a9b4-483abbb21025	8f41459e-67f3-4923-af3f-794cf4f1a3ae	t
2fc5a99d-73dd-4037-a9b4-483abbb21025	f62e00f6-92f6-4f5c-b96c-0f5e6b49cb40	t
2fc5a99d-73dd-4037-a9b4-483abbb21025	70f5cc5e-8eb6-4634-b9a7-6e2c95e69910	t
2fc5a99d-73dd-4037-a9b4-483abbb21025	3320d469-466a-492f-8a0c-c0ecda16e99d	t
2fc5a99d-73dd-4037-a9b4-483abbb21025	a20c2762-8a2c-40bd-b3bc-dd698b08b502	t
2fc5a99d-73dd-4037-a9b4-483abbb21025	155f0dc3-d7be-46fe-a617-37e9b5f131f5	t
2fc5a99d-73dd-4037-a9b4-483abbb21025	38e0337c-7fbd-42d5-9429-f0c812309683	f
2fc5a99d-73dd-4037-a9b4-483abbb21025	c3b840a0-356b-48cc-a0dc-fc230f7b88f7	f
2fc5a99d-73dd-4037-a9b4-483abbb21025	d9a7b902-b808-4392-b8ee-02d808c29131	f
2fc5a99d-73dd-4037-a9b4-483abbb21025	e8a5e75d-d1f9-442c-a730-d724c045a960	f
2fc5a99d-73dd-4037-a9b4-483abbb21025	46db9fb7-d546-4a87-8da6-a9ebddca826f	f
4abcccef-c886-4602-afb9-de5385d6d6f8	8f41459e-67f3-4923-af3f-794cf4f1a3ae	t
4abcccef-c886-4602-afb9-de5385d6d6f8	f62e00f6-92f6-4f5c-b96c-0f5e6b49cb40	t
4abcccef-c886-4602-afb9-de5385d6d6f8	70f5cc5e-8eb6-4634-b9a7-6e2c95e69910	t
4abcccef-c886-4602-afb9-de5385d6d6f8	3320d469-466a-492f-8a0c-c0ecda16e99d	t
4abcccef-c886-4602-afb9-de5385d6d6f8	a20c2762-8a2c-40bd-b3bc-dd698b08b502	t
4abcccef-c886-4602-afb9-de5385d6d6f8	155f0dc3-d7be-46fe-a617-37e9b5f131f5	t
4abcccef-c886-4602-afb9-de5385d6d6f8	38e0337c-7fbd-42d5-9429-f0c812309683	f
4abcccef-c886-4602-afb9-de5385d6d6f8	c3b840a0-356b-48cc-a0dc-fc230f7b88f7	f
4abcccef-c886-4602-afb9-de5385d6d6f8	d9a7b902-b808-4392-b8ee-02d808c29131	f
4abcccef-c886-4602-afb9-de5385d6d6f8	e8a5e75d-d1f9-442c-a730-d724c045a960	f
4abcccef-c886-4602-afb9-de5385d6d6f8	46db9fb7-d546-4a87-8da6-a9ebddca826f	f
7f629080-1afa-4c68-a96f-95b425985b11	8f41459e-67f3-4923-af3f-794cf4f1a3ae	t
7f629080-1afa-4c68-a96f-95b425985b11	f62e00f6-92f6-4f5c-b96c-0f5e6b49cb40	t
7f629080-1afa-4c68-a96f-95b425985b11	70f5cc5e-8eb6-4634-b9a7-6e2c95e69910	t
7f629080-1afa-4c68-a96f-95b425985b11	3320d469-466a-492f-8a0c-c0ecda16e99d	t
7f629080-1afa-4c68-a96f-95b425985b11	a20c2762-8a2c-40bd-b3bc-dd698b08b502	t
7f629080-1afa-4c68-a96f-95b425985b11	155f0dc3-d7be-46fe-a617-37e9b5f131f5	t
7f629080-1afa-4c68-a96f-95b425985b11	38e0337c-7fbd-42d5-9429-f0c812309683	f
7f629080-1afa-4c68-a96f-95b425985b11	c3b840a0-356b-48cc-a0dc-fc230f7b88f7	f
7f629080-1afa-4c68-a96f-95b425985b11	d9a7b902-b808-4392-b8ee-02d808c29131	f
7f629080-1afa-4c68-a96f-95b425985b11	e8a5e75d-d1f9-442c-a730-d724c045a960	f
7f629080-1afa-4c68-a96f-95b425985b11	46db9fb7-d546-4a87-8da6-a9ebddca826f	f
baf52920-6502-4bac-8a7f-07f0eca01bfb	8f41459e-67f3-4923-af3f-794cf4f1a3ae	t
baf52920-6502-4bac-8a7f-07f0eca01bfb	f62e00f6-92f6-4f5c-b96c-0f5e6b49cb40	t
baf52920-6502-4bac-8a7f-07f0eca01bfb	70f5cc5e-8eb6-4634-b9a7-6e2c95e69910	t
baf52920-6502-4bac-8a7f-07f0eca01bfb	3320d469-466a-492f-8a0c-c0ecda16e99d	t
baf52920-6502-4bac-8a7f-07f0eca01bfb	a20c2762-8a2c-40bd-b3bc-dd698b08b502	t
baf52920-6502-4bac-8a7f-07f0eca01bfb	155f0dc3-d7be-46fe-a617-37e9b5f131f5	t
baf52920-6502-4bac-8a7f-07f0eca01bfb	38e0337c-7fbd-42d5-9429-f0c812309683	f
baf52920-6502-4bac-8a7f-07f0eca01bfb	c3b840a0-356b-48cc-a0dc-fc230f7b88f7	f
baf52920-6502-4bac-8a7f-07f0eca01bfb	d9a7b902-b808-4392-b8ee-02d808c29131	f
baf52920-6502-4bac-8a7f-07f0eca01bfb	e8a5e75d-d1f9-442c-a730-d724c045a960	f
baf52920-6502-4bac-8a7f-07f0eca01bfb	46db9fb7-d546-4a87-8da6-a9ebddca826f	f
3bc10d46-f019-4520-867f-a08bd65d35fc	8f41459e-67f3-4923-af3f-794cf4f1a3ae	t
3bc10d46-f019-4520-867f-a08bd65d35fc	f62e00f6-92f6-4f5c-b96c-0f5e6b49cb40	t
3bc10d46-f019-4520-867f-a08bd65d35fc	70f5cc5e-8eb6-4634-b9a7-6e2c95e69910	t
3bc10d46-f019-4520-867f-a08bd65d35fc	3320d469-466a-492f-8a0c-c0ecda16e99d	t
3bc10d46-f019-4520-867f-a08bd65d35fc	a20c2762-8a2c-40bd-b3bc-dd698b08b502	t
3bc10d46-f019-4520-867f-a08bd65d35fc	155f0dc3-d7be-46fe-a617-37e9b5f131f5	t
3bc10d46-f019-4520-867f-a08bd65d35fc	38e0337c-7fbd-42d5-9429-f0c812309683	f
3bc10d46-f019-4520-867f-a08bd65d35fc	c3b840a0-356b-48cc-a0dc-fc230f7b88f7	f
3bc10d46-f019-4520-867f-a08bd65d35fc	d9a7b902-b808-4392-b8ee-02d808c29131	f
3bc10d46-f019-4520-867f-a08bd65d35fc	e8a5e75d-d1f9-442c-a730-d724c045a960	f
3bc10d46-f019-4520-867f-a08bd65d35fc	46db9fb7-d546-4a87-8da6-a9ebddca826f	f
15d81b0f-9e39-4efa-922b-e92cda71445b	e83c6417-8bb0-4e92-aff1-609e2023be96	t
15d81b0f-9e39-4efa-922b-e92cda71445b	b7c90fb7-8ce5-444d-9d0b-20cfad4f55e2	t
15d81b0f-9e39-4efa-922b-e92cda71445b	a21b9e20-0fab-46e8-b2ff-2b3006dced97	t
15d81b0f-9e39-4efa-922b-e92cda71445b	c5fbedfe-1036-49b9-9017-090204e4b37e	t
15d81b0f-9e39-4efa-922b-e92cda71445b	aa17a4a5-99eb-445d-92bf-d3506a1f3803	t
15d81b0f-9e39-4efa-922b-e92cda71445b	e1233098-3105-4b2e-a321-357996d4d01d	t
15d81b0f-9e39-4efa-922b-e92cda71445b	1bf24b28-f28f-4f75-be4e-253041d7b032	f
15d81b0f-9e39-4efa-922b-e92cda71445b	41ac740e-e42d-4b67-8307-0eee77f19d2a	f
15d81b0f-9e39-4efa-922b-e92cda71445b	4f233f94-1cb8-4c86-8333-3fbc412ddf19	f
15d81b0f-9e39-4efa-922b-e92cda71445b	8d4207f9-6418-4742-b7c8-49a4a5f02be0	f
15d81b0f-9e39-4efa-922b-e92cda71445b	33245472-eafd-4629-ade0-782a8359552a	f
0b77f33f-e3a6-4af8-8ee0-bcc58aed148c	e83c6417-8bb0-4e92-aff1-609e2023be96	t
0b77f33f-e3a6-4af8-8ee0-bcc58aed148c	b7c90fb7-8ce5-444d-9d0b-20cfad4f55e2	t
0b77f33f-e3a6-4af8-8ee0-bcc58aed148c	a21b9e20-0fab-46e8-b2ff-2b3006dced97	t
0b77f33f-e3a6-4af8-8ee0-bcc58aed148c	c5fbedfe-1036-49b9-9017-090204e4b37e	t
0b77f33f-e3a6-4af8-8ee0-bcc58aed148c	aa17a4a5-99eb-445d-92bf-d3506a1f3803	t
0b77f33f-e3a6-4af8-8ee0-bcc58aed148c	e1233098-3105-4b2e-a321-357996d4d01d	t
0b77f33f-e3a6-4af8-8ee0-bcc58aed148c	1bf24b28-f28f-4f75-be4e-253041d7b032	f
0b77f33f-e3a6-4af8-8ee0-bcc58aed148c	41ac740e-e42d-4b67-8307-0eee77f19d2a	f
0b77f33f-e3a6-4af8-8ee0-bcc58aed148c	4f233f94-1cb8-4c86-8333-3fbc412ddf19	f
0b77f33f-e3a6-4af8-8ee0-bcc58aed148c	8d4207f9-6418-4742-b7c8-49a4a5f02be0	f
0b77f33f-e3a6-4af8-8ee0-bcc58aed148c	33245472-eafd-4629-ade0-782a8359552a	f
41cff4cd-f0eb-43da-86ca-afd1eba63c87	e83c6417-8bb0-4e92-aff1-609e2023be96	t
41cff4cd-f0eb-43da-86ca-afd1eba63c87	b7c90fb7-8ce5-444d-9d0b-20cfad4f55e2	t
41cff4cd-f0eb-43da-86ca-afd1eba63c87	a21b9e20-0fab-46e8-b2ff-2b3006dced97	t
41cff4cd-f0eb-43da-86ca-afd1eba63c87	c5fbedfe-1036-49b9-9017-090204e4b37e	t
41cff4cd-f0eb-43da-86ca-afd1eba63c87	aa17a4a5-99eb-445d-92bf-d3506a1f3803	t
41cff4cd-f0eb-43da-86ca-afd1eba63c87	e1233098-3105-4b2e-a321-357996d4d01d	t
41cff4cd-f0eb-43da-86ca-afd1eba63c87	1bf24b28-f28f-4f75-be4e-253041d7b032	f
41cff4cd-f0eb-43da-86ca-afd1eba63c87	41ac740e-e42d-4b67-8307-0eee77f19d2a	f
41cff4cd-f0eb-43da-86ca-afd1eba63c87	4f233f94-1cb8-4c86-8333-3fbc412ddf19	f
41cff4cd-f0eb-43da-86ca-afd1eba63c87	8d4207f9-6418-4742-b7c8-49a4a5f02be0	f
41cff4cd-f0eb-43da-86ca-afd1eba63c87	33245472-eafd-4629-ade0-782a8359552a	f
bd878ecf-e199-4ade-8d65-59d06336e887	e83c6417-8bb0-4e92-aff1-609e2023be96	t
bd878ecf-e199-4ade-8d65-59d06336e887	b7c90fb7-8ce5-444d-9d0b-20cfad4f55e2	t
bd878ecf-e199-4ade-8d65-59d06336e887	a21b9e20-0fab-46e8-b2ff-2b3006dced97	t
bd878ecf-e199-4ade-8d65-59d06336e887	c5fbedfe-1036-49b9-9017-090204e4b37e	t
bd878ecf-e199-4ade-8d65-59d06336e887	aa17a4a5-99eb-445d-92bf-d3506a1f3803	t
bd878ecf-e199-4ade-8d65-59d06336e887	e1233098-3105-4b2e-a321-357996d4d01d	t
bd878ecf-e199-4ade-8d65-59d06336e887	1bf24b28-f28f-4f75-be4e-253041d7b032	f
bd878ecf-e199-4ade-8d65-59d06336e887	41ac740e-e42d-4b67-8307-0eee77f19d2a	f
bd878ecf-e199-4ade-8d65-59d06336e887	4f233f94-1cb8-4c86-8333-3fbc412ddf19	f
bd878ecf-e199-4ade-8d65-59d06336e887	8d4207f9-6418-4742-b7c8-49a4a5f02be0	f
bd878ecf-e199-4ade-8d65-59d06336e887	33245472-eafd-4629-ade0-782a8359552a	f
78239338-edf4-48a1-8588-4b24755a42da	e83c6417-8bb0-4e92-aff1-609e2023be96	t
78239338-edf4-48a1-8588-4b24755a42da	b7c90fb7-8ce5-444d-9d0b-20cfad4f55e2	t
78239338-edf4-48a1-8588-4b24755a42da	a21b9e20-0fab-46e8-b2ff-2b3006dced97	t
78239338-edf4-48a1-8588-4b24755a42da	c5fbedfe-1036-49b9-9017-090204e4b37e	t
78239338-edf4-48a1-8588-4b24755a42da	aa17a4a5-99eb-445d-92bf-d3506a1f3803	t
78239338-edf4-48a1-8588-4b24755a42da	e1233098-3105-4b2e-a321-357996d4d01d	t
78239338-edf4-48a1-8588-4b24755a42da	1bf24b28-f28f-4f75-be4e-253041d7b032	f
78239338-edf4-48a1-8588-4b24755a42da	41ac740e-e42d-4b67-8307-0eee77f19d2a	f
78239338-edf4-48a1-8588-4b24755a42da	4f233f94-1cb8-4c86-8333-3fbc412ddf19	f
78239338-edf4-48a1-8588-4b24755a42da	8d4207f9-6418-4742-b7c8-49a4a5f02be0	f
78239338-edf4-48a1-8588-4b24755a42da	33245472-eafd-4629-ade0-782a8359552a	f
d8c9aba6-f739-47ab-ad8d-1eade4d9c355	e83c6417-8bb0-4e92-aff1-609e2023be96	t
d8c9aba6-f739-47ab-ad8d-1eade4d9c355	b7c90fb7-8ce5-444d-9d0b-20cfad4f55e2	t
d8c9aba6-f739-47ab-ad8d-1eade4d9c355	a21b9e20-0fab-46e8-b2ff-2b3006dced97	t
d8c9aba6-f739-47ab-ad8d-1eade4d9c355	c5fbedfe-1036-49b9-9017-090204e4b37e	t
d8c9aba6-f739-47ab-ad8d-1eade4d9c355	aa17a4a5-99eb-445d-92bf-d3506a1f3803	t
d8c9aba6-f739-47ab-ad8d-1eade4d9c355	e1233098-3105-4b2e-a321-357996d4d01d	t
d8c9aba6-f739-47ab-ad8d-1eade4d9c355	1bf24b28-f28f-4f75-be4e-253041d7b032	f
d8c9aba6-f739-47ab-ad8d-1eade4d9c355	41ac740e-e42d-4b67-8307-0eee77f19d2a	f
d8c9aba6-f739-47ab-ad8d-1eade4d9c355	4f233f94-1cb8-4c86-8333-3fbc412ddf19	f
d8c9aba6-f739-47ab-ad8d-1eade4d9c355	8d4207f9-6418-4742-b7c8-49a4a5f02be0	f
d8c9aba6-f739-47ab-ad8d-1eade4d9c355	33245472-eafd-4629-ade0-782a8359552a	f
5a3aacb6-d697-4661-99bd-0587d2820ca3	e83c6417-8bb0-4e92-aff1-609e2023be96	t
5a3aacb6-d697-4661-99bd-0587d2820ca3	b7c90fb7-8ce5-444d-9d0b-20cfad4f55e2	t
5a3aacb6-d697-4661-99bd-0587d2820ca3	a21b9e20-0fab-46e8-b2ff-2b3006dced97	t
5a3aacb6-d697-4661-99bd-0587d2820ca3	c5fbedfe-1036-49b9-9017-090204e4b37e	t
5a3aacb6-d697-4661-99bd-0587d2820ca3	aa17a4a5-99eb-445d-92bf-d3506a1f3803	t
5a3aacb6-d697-4661-99bd-0587d2820ca3	e1233098-3105-4b2e-a321-357996d4d01d	t
5a3aacb6-d697-4661-99bd-0587d2820ca3	1bf24b28-f28f-4f75-be4e-253041d7b032	f
5a3aacb6-d697-4661-99bd-0587d2820ca3	41ac740e-e42d-4b67-8307-0eee77f19d2a	f
5a3aacb6-d697-4661-99bd-0587d2820ca3	4f233f94-1cb8-4c86-8333-3fbc412ddf19	f
5a3aacb6-d697-4661-99bd-0587d2820ca3	8d4207f9-6418-4742-b7c8-49a4a5f02be0	f
5a3aacb6-d697-4661-99bd-0587d2820ca3	33245472-eafd-4629-ade0-782a8359552a	f
\.


--
-- Data for Name: client_scope_role_mapping; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.client_scope_role_mapping (scope_id, role_id) FROM stdin;
38e0337c-7fbd-42d5-9429-f0c812309683	3ce0c332-ff41-43b1-8d35-1470cb1dad43
1bf24b28-f28f-4f75-be4e-253041d7b032	91366d6d-bbcd-4a4a-b0bd-8e7ff4b1ffa6
\.


--
-- Data for Name: component; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.component (id, name, parent_id, provider_id, provider_type, realm_id, sub_type) FROM stdin;
c4c83ae2-eb49-4fa9-984b-73c943b78915	Trusted Hosts	4d0f72ca-22f7-4629-8072-19b75e031b32	trusted-hosts	org.keycloak.services.clientregistration.policy.ClientRegistrationPolicy	4d0f72ca-22f7-4629-8072-19b75e031b32	anonymous
c1366f6f-42b8-4a0b-a7a1-f096f989b204	Consent Required	4d0f72ca-22f7-4629-8072-19b75e031b32	consent-required	org.keycloak.services.clientregistration.policy.ClientRegistrationPolicy	4d0f72ca-22f7-4629-8072-19b75e031b32	anonymous
d771bb14-59d6-4a4e-b425-5f14989afdfe	Full Scope Disabled	4d0f72ca-22f7-4629-8072-19b75e031b32	scope	org.keycloak.services.clientregistration.policy.ClientRegistrationPolicy	4d0f72ca-22f7-4629-8072-19b75e031b32	anonymous
5db8366e-91e7-4d68-a64c-3d16589b2cf8	Max Clients Limit	4d0f72ca-22f7-4629-8072-19b75e031b32	max-clients	org.keycloak.services.clientregistration.policy.ClientRegistrationPolicy	4d0f72ca-22f7-4629-8072-19b75e031b32	anonymous
ad424c46-0b24-4c55-b42f-47ce94d65999	Allowed Protocol Mapper Types	4d0f72ca-22f7-4629-8072-19b75e031b32	allowed-protocol-mappers	org.keycloak.services.clientregistration.policy.ClientRegistrationPolicy	4d0f72ca-22f7-4629-8072-19b75e031b32	anonymous
202bde2e-7c3e-4a61-b08e-91b787bd44e5	Allowed Client Scopes	4d0f72ca-22f7-4629-8072-19b75e031b32	allowed-client-templates	org.keycloak.services.clientregistration.policy.ClientRegistrationPolicy	4d0f72ca-22f7-4629-8072-19b75e031b32	anonymous
d0fa0049-51b7-4128-aada-11bb74cd3413	Allowed Protocol Mapper Types	4d0f72ca-22f7-4629-8072-19b75e031b32	allowed-protocol-mappers	org.keycloak.services.clientregistration.policy.ClientRegistrationPolicy	4d0f72ca-22f7-4629-8072-19b75e031b32	authenticated
ce542eb8-3689-4644-a237-66e2877c8ec7	Allowed Client Scopes	4d0f72ca-22f7-4629-8072-19b75e031b32	allowed-client-templates	org.keycloak.services.clientregistration.policy.ClientRegistrationPolicy	4d0f72ca-22f7-4629-8072-19b75e031b32	authenticated
9c5336b6-644c-413b-88f2-252ff015feea	rsa-generated	4d0f72ca-22f7-4629-8072-19b75e031b32	rsa-generated	org.keycloak.keys.KeyProvider	4d0f72ca-22f7-4629-8072-19b75e031b32	\N
dd953440-f6de-42b3-a443-45647a661b05	rsa-enc-generated	4d0f72ca-22f7-4629-8072-19b75e031b32	rsa-enc-generated	org.keycloak.keys.KeyProvider	4d0f72ca-22f7-4629-8072-19b75e031b32	\N
23cc71d2-72d3-447c-bb7f-a164dd4f0b3a	hmac-generated-hs512	4d0f72ca-22f7-4629-8072-19b75e031b32	hmac-generated	org.keycloak.keys.KeyProvider	4d0f72ca-22f7-4629-8072-19b75e031b32	\N
4235e8f7-ce8b-484d-aaed-86266747af4b	aes-generated	4d0f72ca-22f7-4629-8072-19b75e031b32	aes-generated	org.keycloak.keys.KeyProvider	4d0f72ca-22f7-4629-8072-19b75e031b32	\N
3d4a76a0-7639-4bb1-9855-d80cad06a891	\N	4d0f72ca-22f7-4629-8072-19b75e031b32	declarative-user-profile	org.keycloak.userprofile.UserProfileProvider	4d0f72ca-22f7-4629-8072-19b75e031b32	\N
5b333447-fc76-4105-baba-8b851c87f339	rsa-generated	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	rsa-generated	org.keycloak.keys.KeyProvider	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	\N
453176b9-9549-41cb-a336-89d4f35efbfe	rsa-enc-generated	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	rsa-enc-generated	org.keycloak.keys.KeyProvider	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	\N
c13ec21b-66ab-4104-b98d-888dc467741a	hmac-generated-hs512	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	hmac-generated	org.keycloak.keys.KeyProvider	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	\N
b960e6c1-f565-4e17-b536-990f3868de73	aes-generated	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	aes-generated	org.keycloak.keys.KeyProvider	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	\N
86f0dda4-ed19-475b-998b-9bc38801d1b2	Trusted Hosts	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	trusted-hosts	org.keycloak.services.clientregistration.policy.ClientRegistrationPolicy	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	anonymous
e06b19bb-d187-498c-9242-908e2e969628	Consent Required	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	consent-required	org.keycloak.services.clientregistration.policy.ClientRegistrationPolicy	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	anonymous
0c9010c5-05bf-41ca-9b84-2c649617eff6	Full Scope Disabled	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	scope	org.keycloak.services.clientregistration.policy.ClientRegistrationPolicy	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	anonymous
3f29512e-ce8d-4bf7-b2cb-c3cccfcd2042	Max Clients Limit	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	max-clients	org.keycloak.services.clientregistration.policy.ClientRegistrationPolicy	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	anonymous
cc150b0c-759f-4e29-af95-be5b5529f2d5	Allowed Protocol Mapper Types	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	allowed-protocol-mappers	org.keycloak.services.clientregistration.policy.ClientRegistrationPolicy	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	anonymous
99e1ea7d-c96b-4d9f-b709-d71926ca06fd	Allowed Client Scopes	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	allowed-client-templates	org.keycloak.services.clientregistration.policy.ClientRegistrationPolicy	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	anonymous
0b7c8d7d-bac6-41a6-90d6-20e08d99d917	Allowed Protocol Mapper Types	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	allowed-protocol-mappers	org.keycloak.services.clientregistration.policy.ClientRegistrationPolicy	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	authenticated
dd998c29-a986-4a2d-9977-bb5ac3604882	Allowed Client Scopes	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	allowed-client-templates	org.keycloak.services.clientregistration.policy.ClientRegistrationPolicy	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	authenticated
e510e07f-c84a-4da6-8d1f-c961d7d196ae	\N	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	declarative-user-profile	org.keycloak.userprofile.UserProfileProvider	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	\N
\.


--
-- Data for Name: component_config; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.component_config (id, component_id, name, value) FROM stdin;
efe955bb-410e-4377-9c2e-c44df87ff4d7	5db8366e-91e7-4d68-a64c-3d16589b2cf8	max-clients	200
71800f58-3a8c-41a4-869e-1aa9f9e5a7fe	ce542eb8-3689-4644-a237-66e2877c8ec7	allow-default-scopes	true
a2188287-1396-4bd7-bb3f-42a510e71852	202bde2e-7c3e-4a61-b08e-91b787bd44e5	allow-default-scopes	true
ef83f78f-8f27-4320-a123-37f16db26182	c4c83ae2-eb49-4fa9-984b-73c943b78915	host-sending-registration-request-must-match	true
1652ece6-d246-41a2-8ec8-a774f891ebaa	c4c83ae2-eb49-4fa9-984b-73c943b78915	client-uris-must-match	true
b776fe87-c373-4f58-9cfc-4136ca482c5b	d0fa0049-51b7-4128-aada-11bb74cd3413	allowed-protocol-mapper-types	oidc-usermodel-attribute-mapper
6dd4690f-9ded-4002-aa29-3d9de2ee3cd7	d0fa0049-51b7-4128-aada-11bb74cd3413	allowed-protocol-mapper-types	oidc-usermodel-property-mapper
e89703b2-b557-43ed-ab7b-49b89ab406b5	d0fa0049-51b7-4128-aada-11bb74cd3413	allowed-protocol-mapper-types	oidc-full-name-mapper
db4d8321-4d0c-4244-b797-d5eabb783c3d	d0fa0049-51b7-4128-aada-11bb74cd3413	allowed-protocol-mapper-types	oidc-sha256-pairwise-sub-mapper
39f8a58f-ca2c-4fad-a398-ba48197db139	d0fa0049-51b7-4128-aada-11bb74cd3413	allowed-protocol-mapper-types	oidc-address-mapper
52bf43c9-f725-47d5-96c9-ee820368c33c	d0fa0049-51b7-4128-aada-11bb74cd3413	allowed-protocol-mapper-types	saml-user-property-mapper
c40fed86-3bc8-426b-b0e5-e62ca8b98b22	d0fa0049-51b7-4128-aada-11bb74cd3413	allowed-protocol-mapper-types	saml-user-attribute-mapper
62c60ef0-6a44-4cb7-8343-ee2d8435965e	d0fa0049-51b7-4128-aada-11bb74cd3413	allowed-protocol-mapper-types	saml-role-list-mapper
6ffcad0c-9638-40cf-8dc6-e24c9c4a0848	ad424c46-0b24-4c55-b42f-47ce94d65999	allowed-protocol-mapper-types	saml-user-attribute-mapper
93703719-1f6c-40a3-a2f9-2799eefc9d4a	ad424c46-0b24-4c55-b42f-47ce94d65999	allowed-protocol-mapper-types	oidc-sha256-pairwise-sub-mapper
f605e03e-a4a6-47fc-97e6-a54c91c27dd8	ad424c46-0b24-4c55-b42f-47ce94d65999	allowed-protocol-mapper-types	oidc-usermodel-property-mapper
ea02ca8a-4751-4f11-8867-511238f2ceab	ad424c46-0b24-4c55-b42f-47ce94d65999	allowed-protocol-mapper-types	saml-role-list-mapper
d659a213-fc65-4c2a-9a70-e8a4c398ee63	ad424c46-0b24-4c55-b42f-47ce94d65999	allowed-protocol-mapper-types	saml-user-property-mapper
b366fc06-fafb-41e7-b373-62040a2c73e2	ad424c46-0b24-4c55-b42f-47ce94d65999	allowed-protocol-mapper-types	oidc-full-name-mapper
b4f7ff19-9417-4939-a295-5decd74e23ae	ad424c46-0b24-4c55-b42f-47ce94d65999	allowed-protocol-mapper-types	oidc-usermodel-attribute-mapper
9b979e19-2500-4e84-bd23-3f6ffdd1dc19	ad424c46-0b24-4c55-b42f-47ce94d65999	allowed-protocol-mapper-types	oidc-address-mapper
44b089ab-2412-408d-99e9-3cd0cb2bcb42	dd953440-f6de-42b3-a443-45647a661b05	certificate	MIICmzCCAYMCBgGaifCA4zANBgkqhkiG9w0BAQsFADARMQ8wDQYDVQQDDAZtYXN0ZXIwHhcNMjUxMTE1MjM1MjExWhcNMzUxMTE1MjM1MzUxWjARMQ8wDQYDVQQDDAZtYXN0ZXIwggEiMA0GCSqGSIb3DQEBAQUAA4IBDwAwggEKAoIBAQDLJwcVQQFienhpkQ+ywvvMRLZbhBMPEvv7B3oyPLjvsCttVScJiz2Rr6Kzf3UY7k06qGb8NJGSfLmWJkPkH27xPP6yeaQ7tBcJRx6YwKlY/zWb0wS+IspajXKQvIXLZsumPDFR1c9suZl+CdQWXCrE6qGcELAQBabt+8ybXC2eBjlVq8oRlHy0HPLA5NsjB17ZQ3MMXNb2VCsjXgpllEqBpDo+31gk5EIhaZ4qf9A55ZCXHLgAjW0nrJtBpLewgmv4bbLOt9gb6kKcfZiv6fyHHnDz3O7D8kvuq3EG1M3UKXbXkC0ntgVNEVgP/yZYdWPTPVilm+tWuGd3z6Vk+iiRAgMBAAEwDQYJKoZIhvcNAQELBQADggEBAIsxjZNv5Yb92YKl9D9Djihbc7INz5l8zxDTpb5ukU5FDMKi8vC+To3C8SIqaYNwn0I9pyRlleR+ufExRV/F3NgUnlOfzlBImAbgf6A01K/y1T+TVI7xw2TwMIBYyJJUNvdgsGxBLO/uWsGeK2n1dPkVYaksqAq8ctXgkHhhlMgAJt/hD4XKsZyxsIX0pbJi5YNPRqX2CA+WfIbcj+28BFm+K1PrnKYwjRHGN9eKWQnx/Wm7I1frwTrFaNGM68YGEwCDfv0AlOw2cAKdmmO5bYTbHEEZ0d3Fuu8hLNGAEMvTKud0yuntow5wfQhRSldcE92N7nitU1GPFo1zP7UvaKs=
7a94494c-6986-49b8-81a6-9b5c0be73e77	dd953440-f6de-42b3-a443-45647a661b05	algorithm	RSA-OAEP
8102babb-c035-4bc5-a14c-4275e960a07b	dd953440-f6de-42b3-a443-45647a661b05	keyUse	ENC
3934eecd-ae67-464d-a6b1-fb5d3467d349	dd953440-f6de-42b3-a443-45647a661b05	priority	100
84775119-2b0b-431b-b55b-a39a856fc6de	dd953440-f6de-42b3-a443-45647a661b05	privateKey	MIIEpAIBAAKCAQEAyycHFUEBYnp4aZEPssL7zES2W4QTDxL7+wd6Mjy477ArbVUnCYs9ka+is391GO5NOqhm/DSRkny5liZD5B9u8Tz+snmkO7QXCUcemMCpWP81m9MEviLKWo1ykLyFy2bLpjwxUdXPbLmZfgnUFlwqxOqhnBCwEAWm7fvMm1wtngY5VavKEZR8tBzywOTbIwde2UNzDFzW9lQrI14KZZRKgaQ6Pt9YJORCIWmeKn/QOeWQlxy4AI1tJ6ybQaS3sIJr+G2yzrfYG+pCnH2Yr+n8hx5w89zuw/JL7qtxBtTN1Cl215AtJ7YFTRFYD/8mWHVj0z1YpZvrVrhnd8+lZPookQIDAQABAoIBACONcrSiQfkHSFvnNllZPMJAky5cZI56is0hf53bmRzfVpZFdPW7X7zHgUCLEYXZrHvTvWQtWf2KJNt1WmPJqXt/6m33Ekodh/uIbf8bFnf7/9iDmzygL4wd3XsddwfD92dh+NqiwbB8IbPYSfzYx+ZazooWtI01RAO5kZLt1JDnI5oStTWQKhHZA9Jok0FzI6aSzTZNS/GSbAUjvnNZVQL/YCUn6WJbVN8HZWDnk/wChq/Z/+z85EPy/HxIGeEgl4p9PeExbSOxhHpuxn0LBHrOB5fq7LVD34tyICItHlCq4FpfUwpvAIg3ePsaYYmsYLaZZJMil5kN/C2b4YlKjo0CgYEA6ROEWXE0yOrg5/pUUzrHhqLrwBLZkAewbpANaT7CHQBIaJvUIxf/nkECXd5Xc3HM8jXcgZSTxCRtM8F5cF+7ni7wzEdj0zFDIrI+csWW6fpcafxlxShGVjUVlr272ya5TxoWL3X5LT8ChY+YvOc/hzw5xDQzwdrbdV0j9O8d130CgYEA3yIT/hDVS49a/zWwku7aYPF3znLuSwZ9+rbpDIij3Z+0uskX7dYTGdJNS194s8BvNPUCO77ZleM02/rljRh8Grf3LOgjAzkg3khVU0kxOnlfT67AE0zPt08/F0Z5iOZLof1mDK1BgFjU5s/Di/zWp+iIJ4vE8YGWIOny+8WMaaUCgYEAnLwCKT+GdoH0Yisln56MZE6U6GIEqeVx0LfQPPD2ChiRmL8JhdvyilI/LC6Dcl+ZqVttADqQr7qrML2vU1EdUr9QMJ7lUzTyZ5ejhPy4gnlYwfD34wA1ZG1oKilG9ZVx0e7B8oKL4NBZesVYuddsEh3+3qEYGQl6wM60ilZuI+UCgYEA1+3FhR9LGhT/jWuqlXZZlGj4dKvaGHaO4Vmyi3OLiEQuBHfoFTwOPfW64Q7h4ql9tLTJVYHqVFeMZrkU/YbNSpnus+FtSIg3W4SKNc/luN2Ns7G7pLG3bYBd4KtNn4KlfHyZDfl4IrlURoyWgtjJ7bFkWUiz7LZnzzA2+RiCOhUCgYB/NX2Qe1YyRho4JoCzwEc6gaFdRZyageKA/NR8jZWOhi+AfWu0iMZmGQPLMa2RHQidB2LJsJwPOBHA6H5jCqpnPHp9iVCOU5aqouhOPqVMSrUySgl3UgfUK1s+S53kt95c2ITJJw5a+DNq79GYb2gF7JyJUWbYrCAiX7F7h+/Xfw==
ba1bc724-4213-4848-b341-0cfe0390aa43	3d4a76a0-7639-4bb1-9855-d80cad06a891	kc.user.profile.config	{"attributes":[{"name":"username","displayName":"${username}","validations":{"length":{"min":3,"max":255},"username-prohibited-characters":{},"up-username-not-idn-homograph":{}},"permissions":{"view":["admin","user"],"edit":["admin","user"]},"multivalued":false},{"name":"email","displayName":"${email}","validations":{"email":{},"length":{"max":255}},"permissions":{"view":["admin","user"],"edit":["admin","user"]},"multivalued":false},{"name":"firstName","displayName":"${firstName}","validations":{"length":{"max":255},"person-name-prohibited-characters":{}},"permissions":{"view":["admin","user"],"edit":["admin","user"]},"multivalued":false},{"name":"lastName","displayName":"${lastName}","validations":{"length":{"max":255},"person-name-prohibited-characters":{}},"permissions":{"view":["admin","user"],"edit":["admin","user"]},"multivalued":false}],"groups":[{"name":"user-metadata","displayHeader":"User metadata","displayDescription":"Attributes, which refer to user metadata"}]}
c6218e2d-dab7-4c8d-98a9-847aac07e41f	4235e8f7-ce8b-484d-aaed-86266747af4b	secret	ecrl_ADOdLfu-UFYIMgkxw
8a7f50be-b8ae-4250-876c-edbac7482541	4235e8f7-ce8b-484d-aaed-86266747af4b	priority	100
20429d6a-cea8-4f4e-bd51-c0747883b150	4235e8f7-ce8b-484d-aaed-86266747af4b	kid	6eeb49cc-5a79-4de0-ad96-a46a6a10fbb5
70a64f2f-996c-4d67-80c9-fc4636f0d500	23cc71d2-72d3-447c-bb7f-a164dd4f0b3a	algorithm	HS512
701902b6-fb9b-4456-9795-e8f26cfd5f8a	23cc71d2-72d3-447c-bb7f-a164dd4f0b3a	kid	2a0272d9-02c4-4f7f-bd75-7de795403479
3ca2e36d-b89a-4e0d-8215-fc4d97e587a7	23cc71d2-72d3-447c-bb7f-a164dd4f0b3a	secret	szwaBGAH2tlAaWHUItZ-Rcu-cFcfuH8flOtNtCMhVSQEY2fX_Q3IaiFWwiAJFaiwZEZ-CYQQszNQVEIA-3aNLg4MwnKwWNLieXGbFI1Jxpji_FsZma2N0EhalKjY8SG2Y2iD76BfhPq2YYqhuc7nIuTGvyj8owB7ediHMmAMktI
a6e84e25-bada-4999-85c8-64f70077aaae	23cc71d2-72d3-447c-bb7f-a164dd4f0b3a	priority	100
5ac5655b-5e99-47f3-b5e9-bfaa14e49d2d	9c5336b6-644c-413b-88f2-252ff015feea	privateKey	MIIEowIBAAKCAQEApp77uQKHEcXVQlg0iLwYCS59L7fRARK8RnssnWPKIxUDrIGUqEmH03fOAClnmd+9ENzmZYKP/svT6aDDhv+lOZ4NJW7G5MO773BxCtPKeKw5MvBeXIY3sC7qUcFgTBa5HDoDfHeJ3owgpMjdk9XjsZFnatF6y6ft68+Vx++Au67jle2v48g1bZCZqt+SNDC3VJHfD/dxlD1w1XIWcgx0a6/KFH9u5bSrWxPpbtL1BtwpK+ISHLRUFz3/fl+7oFqaFSgpdrnDAC7uMbuGMcckGiQtiR1nL1q+NOWj/AJ+ROf19M0qnpfW7sMZw7FYuzl0efbjwbLvDdUJ0NvIhQY8UwIDAQABAoIBADrHu2X5Tk0mzaUqGN5j/NbAX8mFv2XxhhoXOhYMLjNSJomk7RyxVAl2KmZENRhDph9czqrg9IuevJOe81uctF0vNNQP0HrD0nkV4ctADB2mJEekJKXfc6Xj5yYQYjh1i7g5fyFZynmIVbvMYN7Whg0Ojr1QSVGvXG/kO6LdCz0qUzZu+8ivF8seXKnX8GHwlJJzkCq1ufR1ZKyiAzKVPoGyjqarhbnqNG+15Pi4LJaGoAL98Jzty7oZwoTKufPAte4KzT1AUb5kU8B6VHI4h2qybDBUZU7LoVmn7vnP5JCUDm2w7YuTXgvZAo9vzqVg6/Ez30g5OyiBSk91wsOetoECgYEA4YXIHOq3HyS6BOxKDjy6KpFZQjGUVN76O0d/JOLT9hs69pFQWKHwb3BoSBUIyw9EdIRKgNjj9NqPMzSUYBke3YDkBFfcEPirXNpkOw68zyiK+SWhVZGc1+hs5tTwQJt5GWIkcIq2SbwdDKZqQfbEw7PsBQTZvZxvV4iTFB+VQk8CgYEAvSNu5RdrFJO1uENnsb4NPj73vgRpcDdOn6cINHneIN9qMU50OGWa+TGZJ00QywW6438LZFKJO+TtMlmXo9PToozRN/zgt+PWR2lBcq6tkazAGqtn/Kz3pyuYAEcmdJO5R+oB5HVPdoebyx3IcFqxzAh7AjakXHlorVBBape9OL0CgYACh3ySDnPVTpUjfv7pn/a6iXzFyEaQmRuXVJrxb/XOmcmUgFa1V8OZjFovDMVXealb4Svwu/36fgUDHwDW/xEgjNSB0/Zs3k0VsoFTRDwL2rmMR8bCbeqjZUDradHz94ppJXehJ30Z4Jk2zhr8+GaGh1sLR12lyb5Z7fcwT5Zd8wKBgE+uj9egCBLBL/uTGip9oOKqcIDzJuCJzGviWMiS1wwOU5S2MqxX0fRN+vHdu8dsgJG7QjdftkUvauadbA8u/Kgsny/xL1MJf4rSQypngOQwXTZfJA4FaMhay0zCrObMHXC4m1d+PJ34/5+QypLbArCsmfYSwyfaVkk92HFpv+QZAoGBAMv29H0AhMGYkoaxBfUaidWHTweOpDlL0XgnK2B2iBFksFD5f75dYCqwfFo9sDJelGKyNX2dI9W8pMsDPLZwPTNExncqKh2U+LCM/9dB9VzZE6+lyWOpdNYJxJlP3X168PNxIF92pqbTnyZQPhIO3piUUtQzO/UAD64FyrkEWU8E
a09ef9eb-45d8-4355-a6fe-8e3eb7b562df	9c5336b6-644c-413b-88f2-252ff015feea	certificate	MIICmzCCAYMCBgGaifCASTANBgkqhkiG9w0BAQsFADARMQ8wDQYDVQQDDAZtYXN0ZXIwHhcNMjUxMTE1MjM1MjExWhcNMzUxMTE1MjM1MzUxWjARMQ8wDQYDVQQDDAZtYXN0ZXIwggEiMA0GCSqGSIb3DQEBAQUAA4IBDwAwggEKAoIBAQCmnvu5AocRxdVCWDSIvBgJLn0vt9EBErxGeyydY8ojFQOsgZSoSYfTd84AKWeZ370Q3OZlgo/+y9PpoMOG/6U5ng0lbsbkw7vvcHEK08p4rDky8F5chjewLupRwWBMFrkcOgN8d4nejCCkyN2T1eOxkWdq0XrLp+3rz5XH74C7ruOV7a/jyDVtkJmq35I0MLdUkd8P93GUPXDVchZyDHRrr8oUf27ltKtbE+lu0vUG3Ckr4hIctFQXPf9+X7ugWpoVKCl2ucMALu4xu4YxxyQaJC2JHWcvWr405aP8An5E5/X0zSqel9buwxnDsVi7OXR59uPBsu8N1QnQ28iFBjxTAgMBAAEwDQYJKoZIhvcNAQELBQADggEBADl6MUt3CxXrrO+0exA/3toe8a8Yg84c72fIu3NJzHP4njyr3l3wQ3ToWQR2YCmSxEMk8e70xkH132s4abBB7KPOpCQmwxwDVNc43Rk1RQ6WxbV0eau7nC94CWZ/v20VK13KhSsbDG7f5zCIhvkQdoFItJWxk/8otSFEplB9KkGuy7O4UE5uZkgQb/FHj0Dx13ymF+uwIl3O86/cRQYZqZ6Va+az5Gcm2ms4x1ONzXKtT71KWnF7t7/wb5pvp8AstDp0YLBzXkhSUIJOAp+twsZZ4H1pKfUNOr1kHVYYU7ZqfmDbJhlhscMpyU1Iq+91LliyEctN5wwj8yiiQiawpes=
d05e987f-68fb-4499-b5c0-c99bf1148b6d	9c5336b6-644c-413b-88f2-252ff015feea	priority	100
04fd20e9-1098-47e8-9d52-dac6e3e57d66	9c5336b6-644c-413b-88f2-252ff015feea	keyUse	SIG
d22d75dc-7a74-4e18-b9ea-0052e30b70c1	453176b9-9549-41cb-a336-89d4f35efbfe	algorithm	RSA-OAEP
d80260ef-7435-4e5a-aa53-94e2bc137d5e	453176b9-9549-41cb-a336-89d4f35efbfe	certificate	MIICnzCCAYcCBgGaihtQ8DANBgkqhkiG9w0BAQsFADATMREwDwYDVQQDDAhtZXRhbWFwYTAeFw0yNTExMTYwMDM4NTdaFw0zNTExMTYwMDQwMzdaMBMxETAPBgNVBAMMCG1ldGFtYXBhMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAlbeSDUzVT9ZMjSfK8swGj5lLrHnmarnR5+OyjlZHCZOmZr/modh4xnu4Rf5fg1RIDobcl5uHTmuj6I8iBBwLC1wfkEl5gaR+3qVN3iVr3KixGwa3Mw1VsOz7PS+7+vtSCYamkC+XCeKqHDNaGEAVdEPzcBAjClFVGQ+0RCJ1+J780mB7IlePzeLhhIZUSThDrpulVgNMZLRGSe8eFqhG7zZqJiBHCBKYF7Q/wpZepqoAc/eh7fuwfAYyub3/fDn39sG/qvPX+xLj2KU6gSFzyHHsEJaaJ9j0PmHHWkmcb5sMLil6AQLcKcq4hQ6JK1LSfVHSmdmnK5IgGdWpsA4ptQIDAQABMA0GCSqGSIb3DQEBCwUAA4IBAQA613+R7QRnYg49mkMWUk7EiEvN7e7YJ8vZQ/Ld0kBRyUe3EClZ8iT39dl2hT/6XLxcYEcaXd+JRBd3qya05JbSeMBqqgI2dR4RicPC/m0vT3qJM9AoC/a84Ve9ZYi1mM7tAXmBC/i/kAnowGUOnt9TcG2E1P84baSf45CrBYa/P0ixOAZDRQAQCeBPBBGUQ+Opw9stj9VSEj7j60TsEoEaXVPOJKl1tpi+IOITzW5UvO0PpVmdA2EdhURukgYsbteRwcyZXXdOR1EhEMR4Wzih4t6maRKbByvmSKtg5r1hic99d0GBu0TE5WElPUl8XQgQX2wuWfLlgZzmvA7V7gX0
824f522f-2391-4686-b23b-b59b37682a93	453176b9-9549-41cb-a336-89d4f35efbfe	privateKey	MIIEpAIBAAKCAQEAlbeSDUzVT9ZMjSfK8swGj5lLrHnmarnR5+OyjlZHCZOmZr/modh4xnu4Rf5fg1RIDobcl5uHTmuj6I8iBBwLC1wfkEl5gaR+3qVN3iVr3KixGwa3Mw1VsOz7PS+7+vtSCYamkC+XCeKqHDNaGEAVdEPzcBAjClFVGQ+0RCJ1+J780mB7IlePzeLhhIZUSThDrpulVgNMZLRGSe8eFqhG7zZqJiBHCBKYF7Q/wpZepqoAc/eh7fuwfAYyub3/fDn39sG/qvPX+xLj2KU6gSFzyHHsEJaaJ9j0PmHHWkmcb5sMLil6AQLcKcq4hQ6JK1LSfVHSmdmnK5IgGdWpsA4ptQIDAQABAoIBAAWwW0AeoIdfVvrRHYTSzFgGBOpZmnAJPgjf7c+7Rwk930eNuKuDMHmoR1T/iK0SlYdZyAWJvx8zd1+1mp8J2sCUgE2JATE0KS74HIiZpurUTSCABZOOyOgHZTeKugucI56hi3A0orpZLsoSCHUd8ELB9zzVnCM++msQnfKt1Yo8H2/VhoOVxDGpybb8V8Ir6+D9dUd2kv7NCA7XqSPYqKcGnPGme+QfucEqotXfi8byLBx61pSVOf4t1dem1jdPP3h+dI7G5g5oE4XQ84EMSBxa9aGJzurLX2dVFJ4rp4uc7PGaXvcJy9UnoXsSqV9fBcxj4TFfBqHO/n8F1DkZnDkCgYEAylc5HkrbnIAW/xsyK555CKG0c9O6bJJJ7qYcbijmKxAX84J+k3v+fo7nssbMvbUOIBNdm1//s9P6xsdqq+5r7VNQQdJ0o0wrD/UPDByMhXrXTXytTgTYquN1AJ0nLtpVNh8NrNDPHEtEicepgxsbfQxYaLZ74t+KSbH/MzXPjukCgYEAvWvDYPFCJclQR2KddN3fOOaTOpBBRXQXwZ1tRqJZRxsnNGHzAzuFoVHc+RPoF/zyqQdz5+2VVRnClcMfF2Z8uREWjxERTZTBO7QLPRFcWS0jKoqdNB9FPt/FYguRvUCENG1lZmWN/wuhvrefheSWgo3eZOb3r2TeqP3Xnqd+fO0CgYEAxOzk60WBvSuwtfGa/3bJZwwyGvR6oIYzrC9AxjnJ4SlVlipv1Ew+IKAmggkXZJ6cs70FQl3I+BScIfAdMl3l7mFCX/1ahT9xPaOMVIZIgPRQLNrltGPlF1QuID3Sz7ewbO8GGSZUG75pYwrOQIoWU7q7JJZNtj1HUngI3qdFbVkCgYAfFExlXpBs5MAQRmTxZOoYSvTDOiILhEXVlb/1Q/QED7d6B8w4ro55bpYkJBkDvpQOGdPxrPDAms5rhi1WyJEUSHJ8HN/K6+pcomjppyyQ0TAg7cdnYu4Yp9yZ/q318F0AwSZPC8ClpUHvqe85p8zuNNrVkXP4SkOiVKwJMxA07QKBgQCIOPK1aKVhCr3c9av+ZnX8cV3TdGdKOMrOShC24BdOQfXH3Q5EGlB2D6fZrARj1pSKKXfupXNcZATzTrvzrdnakqqVLWZtxqY6w7qdlDnQyl2N3qH3nObPsdprnCQEvTFWp21MMyBqhttdn/pGUkRIMcVPNqKjD0TkUB21UUWf4A==
ed5f2a17-0082-4491-9660-6c2e95cf10f1	453176b9-9549-41cb-a336-89d4f35efbfe	keyUse	ENC
53ce1d11-2eb6-464f-8c59-ff6a635ad4ed	453176b9-9549-41cb-a336-89d4f35efbfe	priority	100
6a80a43c-ac37-4ab2-83a2-df4dd31d50d3	5b333447-fc76-4105-baba-8b851c87f339	privateKey	MIIEpAIBAAKCAQEAxeOBwqEeaj380jYnTSBMX2iu3v+7TzC27pdt1rKvdRxBCV8O9KVjMvchjNpG9ROV6AUtXN76imnF+W8dwhn0bFi1F39Vc+Z4I5bQ+2+sNCzJ8IaIvPmvcuCBxSd+J78TD5whKoCAH9MNMKXdE8fo485D+7Mt440/As4ygxqjHalf34ZejKGZllJLeyBVOi2eg/Dy541Wm4lkDYR92S4fZvmapkX6Mhv6uPt/dPD7IGvHR8U6yIEWHxOuGnlw3HGwvOhGDfTezmlpVe5kCCf7y1Nqd2megElHbmsRqS0i6Bv2NX9ossDWJ5G35kRzAPdTceVW6CvJS6fP0WiG4vhVDwIDAQABAoIBABBaxsz3aenCk77VJkGz4Kal99s1lsfAW+4Iv9WAUQtEZC+fwT8A3YZHHGkQBSXuEh6UhvTnohyHCgtHtAA9tZCwHXoCq7pMxYhox37FnPLMR32ZxiVFcXWfY7o6kwI6mBsF0/aM8N8wdHpHyvypMfCEiePRzCzD7f2PsxGuGuWxhjI8c/Ww3A60nSrxgaosQ/Kxp1qXODWs8Y6hF2a7+paemQQuJ1aCjuQQUea0NYxlO/Bbd3HYO/Yr5pBEC44gcbGKVQj+1qTs7s/QLzS+e9Z+9liRkOe1EaIrK6HPO8D/M5zSOgtJUWSy7rbh0vQTGWfnebOPrYvkqdREXH2ekhkCgYEA9CdolMYpS0UmFVw0AywaPOERKKAOA0xEaElrc2NMvrkyePRUDcJsw018EGlEJ+xtZRqDSCOjrkL6+wJz0d0bchlJ0RQsMRM59KykLe3iTKEO1DFPqFxWYb4ectatikwk3y3eXmPND5ZTwfJtIi8mArk9ZaCTBn3O9sQDM5jgPcUCgYEAz31yPZD9qqUlSQggJBDqNVXqO7vh8bqxvmPCCpQ40UANcmLQ+LWb9f4F+0cxCxKWhxgIT3Dflso4pamxl+ZNcjyk77zNkFwP4TVNmQPF8r0MmhPA0GkVCZ06v4Oy/kOhSrxsVL3NQSefQjr24V/0gS7WqI3AMK7ExgogJEMgqMMCgYEA7xZcSjwXGfd4CLjG0khw1ScNN3ws3LvlzT4Ac/lMoQQYUevpF6RJ/6K0GBoNPQ9APR6OaqlD0xUSU5WeN2fPRZdP+udHMzOBsIETMUrfLW0WaWJ0gAkUKhkUFh71yBUykj6HoGUY3Oe305gDmNMU5NvjLM7myxeOAYYHIJLXHIUCgYEAo+toGEl2jZzAcwzvT27piM9iKGTLIIyspUvsXS0yIeXneamljAb1uoY/tX9NuICr2PhcgF4c1eTWkdIZEncIUiqk5x0SjWydwv64Wh1IAffmf8cBOeT6kMjdQ7XI7+UABKoNL3lvMX0a7Vjl97E12eTmAu1Rm2RG4mnXcK5zm78CgYAm+FgWQW0KBpB4smQ/XJJo9tqW/9qXcOJQZ2frAFOmleyW1YQUv7IUP8VUdZmvWf2IdC83grhYJqMWydVTIm4eFCQ+vVOxfRsUzfAP97ieF90omWshhLNxjgqBlqUHbE02CFuuA2+tbj4TEchqkU184eA/SnCsUbYn6EcDuusBsA==
e6175686-1df3-471f-945d-49f715d62743	5b333447-fc76-4105-baba-8b851c87f339	priority	100
96d90610-292e-4758-bd17-aa8de85f4997	5b333447-fc76-4105-baba-8b851c87f339	certificate	MIICnzCCAYcCBgGaihtP7zANBgkqhkiG9w0BAQsFADATMREwDwYDVQQDDAhtZXRhbWFwYTAeFw0yNTExMTYwMDM4NTdaFw0zNTExMTYwMDQwMzdaMBMxETAPBgNVBAMMCG1ldGFtYXBhMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAxeOBwqEeaj380jYnTSBMX2iu3v+7TzC27pdt1rKvdRxBCV8O9KVjMvchjNpG9ROV6AUtXN76imnF+W8dwhn0bFi1F39Vc+Z4I5bQ+2+sNCzJ8IaIvPmvcuCBxSd+J78TD5whKoCAH9MNMKXdE8fo485D+7Mt440/As4ygxqjHalf34ZejKGZllJLeyBVOi2eg/Dy541Wm4lkDYR92S4fZvmapkX6Mhv6uPt/dPD7IGvHR8U6yIEWHxOuGnlw3HGwvOhGDfTezmlpVe5kCCf7y1Nqd2megElHbmsRqS0i6Bv2NX9ossDWJ5G35kRzAPdTceVW6CvJS6fP0WiG4vhVDwIDAQABMA0GCSqGSIb3DQEBCwUAA4IBAQBaDGLGNG4z+TFfelZr8dDC/KjsM6Cd0L+LHW0n1ATSsoKvbKtRvAuohYwXRIrgxQxzjyy3teeqv7JId2SKgPB4oShS/Hw8a9YHr9wKNSIW/ipcb1EImmlFIxOW4ge+1wFlY66wy11rZUlJxClkMM0L5/NYrHnrfY+N6oBe2K09P2YzZqtIHQnKlBKJ+Az3ddPVVc8i+nypTDX0y4+NBIIsxRDaws6d6RpajCIY22NfaMkvKlo1wN6Hl+oEhxzlLpXc4Z3fiwbmGMyRFX8APRtxVd8OWpw/CoGL6amddEtlv75mYfgYMtdoFC2uppkOJnJzBhea0BkSVj/OM2zXCre7
e94e2e6a-b218-42cf-b136-f9501b2b3fe9	5b333447-fc76-4105-baba-8b851c87f339	keyUse	SIG
182a5723-cf46-425d-b57b-d253fd7e2520	b960e6c1-f565-4e17-b536-990f3868de73	kid	12d80e74-797a-45ee-b787-56ba7c7297d1
d461313e-a9e6-48dd-ab7c-606a2aaa415e	b960e6c1-f565-4e17-b536-990f3868de73	secret	6T_9sKBKGiMcwcuxBbhXcQ
875dec2a-f0f4-4269-9628-41fd8662fe90	b960e6c1-f565-4e17-b536-990f3868de73	priority	100
d53edf8d-e182-4700-b18c-93bf1d0e815a	c13ec21b-66ab-4104-b98d-888dc467741a	algorithm	HS512
dd79b5ef-9f7f-490b-a8c1-4d849c83c754	c13ec21b-66ab-4104-b98d-888dc467741a	secret	uP9xIj1csNMkv6bEqv7cyYwW5skGxlrHHE4E1bHvR8B37N7XEaPhpL1DKcAdExTEueUzut5xFTRnHwLdHawaCjphMe8k07cNig469WjDiKyjg5JM36yh-somvs1X7SyCgCP2KD1YgyWuPZyXS8V4_HCsXwZwHxLRk8Ri35V8knc
d3bf86b2-3a61-4c32-8387-2bedcf26aee3	c13ec21b-66ab-4104-b98d-888dc467741a	kid	9b6ada58-6a26-4b3a-8c5a-37de71bf4cff
5dbd9457-cb75-4823-bd41-1d8379b427ca	c13ec21b-66ab-4104-b98d-888dc467741a	priority	100
90b17bea-7239-4e3b-b5e2-21379fed6ede	86f0dda4-ed19-475b-998b-9bc38801d1b2	client-uris-must-match	true
56583088-7cd6-4d6c-820b-d7aaf684db36	86f0dda4-ed19-475b-998b-9bc38801d1b2	host-sending-registration-request-must-match	true
98831482-678b-4e77-8daf-beeb7e1b2ed3	3f29512e-ce8d-4bf7-b2cb-c3cccfcd2042	max-clients	200
a4b4722f-a0c6-4c51-a473-6155d16b73a2	cc150b0c-759f-4e29-af95-be5b5529f2d5	allowed-protocol-mapper-types	saml-user-attribute-mapper
7fbdc795-ae25-435a-b295-7fe0260cb2db	cc150b0c-759f-4e29-af95-be5b5529f2d5	allowed-protocol-mapper-types	saml-user-property-mapper
8ab02b00-d0d1-4116-9d8c-4781049f4d2b	cc150b0c-759f-4e29-af95-be5b5529f2d5	allowed-protocol-mapper-types	oidc-usermodel-attribute-mapper
0557f666-8462-4350-84de-979fc30b811d	cc150b0c-759f-4e29-af95-be5b5529f2d5	allowed-protocol-mapper-types	oidc-sha256-pairwise-sub-mapper
d4e6d65d-702c-4842-80e9-5975f1f9a3a0	cc150b0c-759f-4e29-af95-be5b5529f2d5	allowed-protocol-mapper-types	oidc-full-name-mapper
2c4cd1ea-34f6-437e-9a59-d43a8712b236	cc150b0c-759f-4e29-af95-be5b5529f2d5	allowed-protocol-mapper-types	oidc-usermodel-property-mapper
8665765f-b135-4999-a5e4-0bb23c09ecb3	cc150b0c-759f-4e29-af95-be5b5529f2d5	allowed-protocol-mapper-types	saml-role-list-mapper
581afcc4-ad96-4dd0-8001-b7ee66646b22	cc150b0c-759f-4e29-af95-be5b5529f2d5	allowed-protocol-mapper-types	oidc-address-mapper
3f94cec2-b919-4041-ba3e-d0c6bb05ec28	99e1ea7d-c96b-4d9f-b709-d71926ca06fd	allow-default-scopes	true
69cd923d-3ff0-46d7-80dc-bff1b7b44014	0b7c8d7d-bac6-41a6-90d6-20e08d99d917	allowed-protocol-mapper-types	saml-user-attribute-mapper
bb1d3033-3d27-482d-b307-b8336b77154b	0b7c8d7d-bac6-41a6-90d6-20e08d99d917	allowed-protocol-mapper-types	oidc-usermodel-attribute-mapper
c3364b7e-3887-4a3c-8f68-1b85f01a5c45	0b7c8d7d-bac6-41a6-90d6-20e08d99d917	allowed-protocol-mapper-types	oidc-address-mapper
e9ce6f56-3338-4f32-a10c-5bb041415891	0b7c8d7d-bac6-41a6-90d6-20e08d99d917	allowed-protocol-mapper-types	oidc-sha256-pairwise-sub-mapper
62699ca7-3558-4035-8b6d-d9b7d9402e24	0b7c8d7d-bac6-41a6-90d6-20e08d99d917	allowed-protocol-mapper-types	saml-role-list-mapper
f57b4fd2-f11a-474f-8917-98653cd589b0	0b7c8d7d-bac6-41a6-90d6-20e08d99d917	allowed-protocol-mapper-types	saml-user-property-mapper
9eb16b12-051f-49fa-b98a-a20d3bbaea75	0b7c8d7d-bac6-41a6-90d6-20e08d99d917	allowed-protocol-mapper-types	oidc-full-name-mapper
d4d784e0-4366-457a-80aa-50bc5d1d6603	0b7c8d7d-bac6-41a6-90d6-20e08d99d917	allowed-protocol-mapper-types	oidc-usermodel-property-mapper
85c6139a-08a7-4c03-84ae-58773d9734af	dd998c29-a986-4a2d-9977-bb5ac3604882	allow-default-scopes	true
c3bbf9e3-2df6-4567-b2e6-e9921a16d187	e510e07f-c84a-4da6-8d1f-c961d7d196ae	kc.user.profile.config	{"attributes":[{"name":"username","displayName":"${username}","validations":{"length":{"min":3,"max":255},"username-prohibited-characters":{},"up-username-not-idn-homograph":{}},"permissions":{"view":["admin","user"],"edit":["admin","user"]},"multivalued":false},{"name":"email","displayName":"${email}","validations":{"email":{},"length":{"max":255}},"required":{"roles":["user"]},"permissions":{"view":["admin","user"],"edit":["admin","user"]},"multivalued":false},{"name":"firstName","displayName":"${firstName}","validations":{"length":{"max":255},"person-name-prohibited-characters":{}},"required":{"roles":["user"]},"permissions":{"view":["admin","user"],"edit":["admin","user"]},"multivalued":false},{"name":"lastName","displayName":"${lastName}","validations":{"length":{"max":255},"person-name-prohibited-characters":{}},"required":{"roles":["user"]},"permissions":{"view":["admin","user"],"edit":["admin","user"]},"multivalued":false},{"name":"birthday","displayName":"${profile.attributes.birthday}","validations":{"iso-date":{}},"annotations":{},"required":{"roles":["user"]},"permissions":{"view":["admin","user"],"edit":["admin","user"]},"multivalued":false}],"groups":[{"name":"user-metadata","displayHeader":"User metadata","displayDescription":"Attributes, which refer to user metadata"}]}
\.


--
-- Data for Name: composite_role; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.composite_role (composite, child_role) FROM stdin;
8165480b-2bde-4d33-b943-f85a20669068	a8498808-9b6c-4476-99d0-0269c65db001
8165480b-2bde-4d33-b943-f85a20669068	645e748c-1c8e-4d5a-bf1b-52565b98434d
8165480b-2bde-4d33-b943-f85a20669068	43838a06-5a88-4aeb-a620-a51c587a945c
8165480b-2bde-4d33-b943-f85a20669068	2ac4a7ba-2be6-4248-9e5f-9f8a8b8d7e56
8165480b-2bde-4d33-b943-f85a20669068	33c98d15-1e33-4854-ac9f-c3cb013f66bd
8165480b-2bde-4d33-b943-f85a20669068	080dc80f-e381-41ec-8826-f0f087f3eb36
8165480b-2bde-4d33-b943-f85a20669068	ef6ee3ea-9f75-45ea-853b-002b5933bf5e
8165480b-2bde-4d33-b943-f85a20669068	07a88a9c-2b63-4241-b526-5ca17fc978c2
8165480b-2bde-4d33-b943-f85a20669068	a6a373df-5d44-4d93-8f37-d68b066a5a06
8165480b-2bde-4d33-b943-f85a20669068	4bfb9ff5-e051-412d-ba71-2396db1954a5
8165480b-2bde-4d33-b943-f85a20669068	fd9b3d70-519e-445c-a750-939f347bc83a
8165480b-2bde-4d33-b943-f85a20669068	b7aa5d33-2c89-4a97-bf86-85fb0e440061
8165480b-2bde-4d33-b943-f85a20669068	1ec28277-72cb-4095-a1d1-092c35ca8218
8165480b-2bde-4d33-b943-f85a20669068	8caed97b-4f66-45b1-99de-fd14bb71bc6d
8165480b-2bde-4d33-b943-f85a20669068	420b874f-9ddb-4fe3-a1e5-d7adf2e8f1a5
8165480b-2bde-4d33-b943-f85a20669068	90ac80a3-8f4a-4942-90c9-e7bcb29b3b57
8165480b-2bde-4d33-b943-f85a20669068	c4b4e2e1-fec0-4d2a-81d2-3a147af7178a
8165480b-2bde-4d33-b943-f85a20669068	672afcde-8884-4361-9944-d3aa763b9c15
0b483fe7-0d0b-49de-921c-d78c14f19eef	375f206b-0ce7-4224-923f-5d5e82cea331
2ac4a7ba-2be6-4248-9e5f-9f8a8b8d7e56	420b874f-9ddb-4fe3-a1e5-d7adf2e8f1a5
2ac4a7ba-2be6-4248-9e5f-9f8a8b8d7e56	672afcde-8884-4361-9944-d3aa763b9c15
33c98d15-1e33-4854-ac9f-c3cb013f66bd	90ac80a3-8f4a-4942-90c9-e7bcb29b3b57
0b483fe7-0d0b-49de-921c-d78c14f19eef	a62d6065-19b6-4365-b055-d27bc750f46d
a62d6065-19b6-4365-b055-d27bc750f46d	9e150400-d0ff-4d59-91ea-106c7dfa8b2a
f35d3bc2-d5af-4f59-8495-b31c2115c67b	6d2a0a1f-ea08-4ca8-8082-03a63d71d96f
8165480b-2bde-4d33-b943-f85a20669068	ce2dfbd1-91a0-411f-a8f9-7824ad0ad851
0b483fe7-0d0b-49de-921c-d78c14f19eef	3ce0c332-ff41-43b1-8d35-1470cb1dad43
0b483fe7-0d0b-49de-921c-d78c14f19eef	6b4f3ee3-3752-41aa-af68-01ba69a794d8
8165480b-2bde-4d33-b943-f85a20669068	37f3db72-fe19-4706-959c-5297053c9176
8165480b-2bde-4d33-b943-f85a20669068	db058219-2b86-4268-b40a-16679f942d0d
8165480b-2bde-4d33-b943-f85a20669068	11310786-f62e-4c18-8511-8b7ceb1f51c7
8165480b-2bde-4d33-b943-f85a20669068	88d5c6d8-9e6f-4e47-94a0-48a96a6a1e68
8165480b-2bde-4d33-b943-f85a20669068	0d3bf480-1093-4bcd-a3cf-f7e0ae5fab62
8165480b-2bde-4d33-b943-f85a20669068	7ae4fbc2-8e98-4bcc-9d37-abdc0ee8fb7a
8165480b-2bde-4d33-b943-f85a20669068	7584663c-adfe-40fe-b47c-a1b4d7b380c5
8165480b-2bde-4d33-b943-f85a20669068	f376d695-45de-4727-81eb-18de186bdac4
8165480b-2bde-4d33-b943-f85a20669068	1e880a51-5ee0-47e4-a8d1-00861c3335cb
8165480b-2bde-4d33-b943-f85a20669068	11ddecd0-4c79-4cd4-8930-28d7aef4d9ae
8165480b-2bde-4d33-b943-f85a20669068	a65d38af-12f5-45f7-bdb6-8f5b070081a0
8165480b-2bde-4d33-b943-f85a20669068	34f7c658-0055-48d6-be7b-92157d745ed0
8165480b-2bde-4d33-b943-f85a20669068	69d1db65-bea6-455c-a10e-647df89d54df
8165480b-2bde-4d33-b943-f85a20669068	200417c2-eb77-4fa7-a50f-0e0610fda800
8165480b-2bde-4d33-b943-f85a20669068	b83219e2-dba8-4cd0-8c0b-e5c20355f2eb
8165480b-2bde-4d33-b943-f85a20669068	92c6740e-efc7-4c60-b9fc-b32537a3e512
8165480b-2bde-4d33-b943-f85a20669068	0c8a20df-f607-4bc7-a332-c1d5a4395517
11310786-f62e-4c18-8511-8b7ceb1f51c7	200417c2-eb77-4fa7-a50f-0e0610fda800
11310786-f62e-4c18-8511-8b7ceb1f51c7	0c8a20df-f607-4bc7-a332-c1d5a4395517
88d5c6d8-9e6f-4e47-94a0-48a96a6a1e68	b83219e2-dba8-4cd0-8c0b-e5c20355f2eb
dc83939a-e05f-42dd-a83c-3e342fed9bcf	88c99bab-13b0-44a4-9de6-272c7567586f
dc83939a-e05f-42dd-a83c-3e342fed9bcf	7966fd51-9885-410e-b76d-b46285de0ee9
dc83939a-e05f-42dd-a83c-3e342fed9bcf	4744f07a-44eb-4561-818d-dc4858b46851
dc83939a-e05f-42dd-a83c-3e342fed9bcf	0cb74dec-5b82-4c17-a871-5e0e51a9e2b9
dc83939a-e05f-42dd-a83c-3e342fed9bcf	99fa7425-a388-410c-abfe-9d57ab3edca3
dc83939a-e05f-42dd-a83c-3e342fed9bcf	0296affc-96b3-48e0-9089-6631d02b04af
dc83939a-e05f-42dd-a83c-3e342fed9bcf	2b8946fc-3474-4cca-a2f0-be0922b2c813
dc83939a-e05f-42dd-a83c-3e342fed9bcf	5ed1c01f-a3a8-4ab2-ad2e-541842b14bcd
dc83939a-e05f-42dd-a83c-3e342fed9bcf	304c6600-5b1d-48a1-9e37-1c72cc978af6
dc83939a-e05f-42dd-a83c-3e342fed9bcf	b19f38da-4053-4f78-a3ed-9dcc24a62a3a
dc83939a-e05f-42dd-a83c-3e342fed9bcf	be690ff0-11ac-4be9-a725-2a1bae78767e
dc83939a-e05f-42dd-a83c-3e342fed9bcf	b2621188-0f60-473d-afe6-d6946fd0f3c2
dc83939a-e05f-42dd-a83c-3e342fed9bcf	a7469e5c-50a7-4dac-8d43-b11d281b8116
dc83939a-e05f-42dd-a83c-3e342fed9bcf	fc113a9c-0b4b-4254-bdb8-022f6b18f02f
dc83939a-e05f-42dd-a83c-3e342fed9bcf	790ef9d4-5631-4c6f-9ee4-d2ce358ac18d
dc83939a-e05f-42dd-a83c-3e342fed9bcf	70d93d93-0963-4bd1-bc5c-960b4bec751b
dc83939a-e05f-42dd-a83c-3e342fed9bcf	e0411699-1008-4b93-9251-639b21e86333
0cb74dec-5b82-4c17-a871-5e0e51a9e2b9	790ef9d4-5631-4c6f-9ee4-d2ce358ac18d
2bc2ae90-0c09-4b47-8019-605789ea3a78	41b3fc1e-c9fd-4723-8367-15ee540d2611
4744f07a-44eb-4561-818d-dc4858b46851	e0411699-1008-4b93-9251-639b21e86333
4744f07a-44eb-4561-818d-dc4858b46851	fc113a9c-0b4b-4254-bdb8-022f6b18f02f
2bc2ae90-0c09-4b47-8019-605789ea3a78	0e08e27a-a621-4aaf-83df-775c7c90885d
0e08e27a-a621-4aaf-83df-775c7c90885d	aff79dcc-a655-42d8-9416-cfe43fceb6da
27ee8601-ec22-48e5-bb1b-54e48c47fb19	35abed44-7c51-4a7f-86cf-fad8dd3fd546
8165480b-2bde-4d33-b943-f85a20669068	31464a70-a6a6-46cb-803c-399a0f2a5836
dc83939a-e05f-42dd-a83c-3e342fed9bcf	cffda139-4643-44c7-a1e3-bfbc54091fd7
2bc2ae90-0c09-4b47-8019-605789ea3a78	91366d6d-bbcd-4a4a-b0bd-8e7ff4b1ffa6
2bc2ae90-0c09-4b47-8019-605789ea3a78	25786de3-2bd4-4e39-8e93-06b80e5049db
\.


--
-- Data for Name: credential; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.credential (id, salt, type, user_id, created_date, user_label, secret_data, credential_data, priority, version) FROM stdin;
e4f40c74-1267-49ec-8043-c7804cdc62ec	\N	password	92546fa8-469f-4f87-9613-6441e211f934	1763251150021	My password	{"value":"hmO8xoZR2cvt4LTWCAL8tz0yDk73k5gtwQtmyQEnFdg=","salt":"V7fgIhSiKdIhtlMji43gAA==","additionalParameters":{}}	{"hashIterations":5,"algorithm":"argon2","additionalParameters":{"hashLength":["32"],"memory":["7168"],"type":["id"],"version":["1.3"],"parallelism":["1"]}}	10	1
05602e8c-b3b3-4f91-8307-6aceb388e08a	\N	password	2e833ed8-04a5-493e-8138-5ae54f27fdd7	1763253802147	My password	{"value":"RDfU46UVu7PgXprEFeajDIitQL3A0QuDCbbY8X4cwDM=","salt":"a5/1A/Z6XAPlbqD+6tSsIw==","additionalParameters":{}}	{"hashIterations":5,"algorithm":"argon2","additionalParameters":{"hashLength":["32"],"memory":["7168"],"type":["id"],"version":["1.3"],"parallelism":["1"]}}	10	3
\.


--
-- Data for Name: databasechangelog; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.databasechangelog (id, author, filename, dateexecuted, orderexecuted, exectype, md5sum, description, comments, tag, liquibase, contexts, labels, deployment_id) FROM stdin;
1.0.0.Final-KEYCLOAK-5461	sthorger@redhat.com	META-INF/jpa-changelog-1.0.0.Final.xml	2025-11-15 20:53:27.750516	1	EXECUTED	9:6f1016664e21e16d26517a4418f5e3df	createTable tableName=APPLICATION_DEFAULT_ROLES; createTable tableName=CLIENT; createTable tableName=CLIENT_SESSION; createTable tableName=CLIENT_SESSION_ROLE; createTable tableName=COMPOSITE_ROLE; createTable tableName=CREDENTIAL; createTable tab...		\N	4.33.0	\N	\N	3250785888
1.0.0.Final-KEYCLOAK-5461	sthorger@redhat.com	META-INF/db2-jpa-changelog-1.0.0.Final.xml	2025-11-15 20:53:27.794323	2	MARK_RAN	9:828775b1596a07d1200ba1d49e5e3941	createTable tableName=APPLICATION_DEFAULT_ROLES; createTable tableName=CLIENT; createTable tableName=CLIENT_SESSION; createTable tableName=CLIENT_SESSION_ROLE; createTable tableName=COMPOSITE_ROLE; createTable tableName=CREDENTIAL; createTable tab...		\N	4.33.0	\N	\N	3250785888
1.1.0.Beta1	sthorger@redhat.com	META-INF/jpa-changelog-1.1.0.Beta1.xml	2025-11-15 20:53:28.921424	3	EXECUTED	9:5f090e44a7d595883c1fb61f4b41fd38	delete tableName=CLIENT_SESSION_ROLE; delete tableName=CLIENT_SESSION; delete tableName=USER_SESSION; createTable tableName=CLIENT_ATTRIBUTES; createTable tableName=CLIENT_SESSION_NOTE; createTable tableName=APP_NODE_REGISTRATIONS; addColumn table...		\N	4.33.0	\N	\N	3250785888
1.1.0.Final	sthorger@redhat.com	META-INF/jpa-changelog-1.1.0.Final.xml	2025-11-15 20:53:28.938793	4	EXECUTED	9:c07e577387a3d2c04d1adc9aaad8730e	renameColumn newColumnName=EVENT_TIME, oldColumnName=TIME, tableName=EVENT_ENTITY		\N	4.33.0	\N	\N	3250785888
1.2.0.Beta1	psilva@redhat.com	META-INF/jpa-changelog-1.2.0.Beta1.xml	2025-11-15 20:53:29.285853	5	EXECUTED	9:b68ce996c655922dbcd2fe6b6ae72686	delete tableName=CLIENT_SESSION_ROLE; delete tableName=CLIENT_SESSION_NOTE; delete tableName=CLIENT_SESSION; delete tableName=USER_SESSION; createTable tableName=PROTOCOL_MAPPER; createTable tableName=PROTOCOL_MAPPER_CONFIG; createTable tableName=...		\N	4.33.0	\N	\N	3250785888
1.2.0.Beta1	psilva@redhat.com	META-INF/db2-jpa-changelog-1.2.0.Beta1.xml	2025-11-15 20:53:29.300491	6	MARK_RAN	9:543b5c9989f024fe35c6f6c5a97de88e	delete tableName=CLIENT_SESSION_ROLE; delete tableName=CLIENT_SESSION_NOTE; delete tableName=CLIENT_SESSION; delete tableName=USER_SESSION; createTable tableName=PROTOCOL_MAPPER; createTable tableName=PROTOCOL_MAPPER_CONFIG; createTable tableName=...		\N	4.33.0	\N	\N	3250785888
1.2.0.RC1	bburke@redhat.com	META-INF/jpa-changelog-1.2.0.CR1.xml	2025-11-15 20:53:29.573209	7	EXECUTED	9:765afebbe21cf5bbca048e632df38336	delete tableName=CLIENT_SESSION_ROLE; delete tableName=CLIENT_SESSION_NOTE; delete tableName=CLIENT_SESSION; delete tableName=USER_SESSION_NOTE; delete tableName=USER_SESSION; createTable tableName=MIGRATION_MODEL; createTable tableName=IDENTITY_P...		\N	4.33.0	\N	\N	3250785888
1.2.0.RC1	bburke@redhat.com	META-INF/db2-jpa-changelog-1.2.0.CR1.xml	2025-11-15 20:53:29.587	8	MARK_RAN	9:db4a145ba11a6fdaefb397f6dbf829a1	delete tableName=CLIENT_SESSION_ROLE; delete tableName=CLIENT_SESSION_NOTE; delete tableName=CLIENT_SESSION; delete tableName=USER_SESSION_NOTE; delete tableName=USER_SESSION; createTable tableName=MIGRATION_MODEL; createTable tableName=IDENTITY_P...		\N	4.33.0	\N	\N	3250785888
1.2.0.Final	keycloak	META-INF/jpa-changelog-1.2.0.Final.xml	2025-11-15 20:53:29.608425	9	EXECUTED	9:9d05c7be10cdb873f8bcb41bc3a8ab23	update tableName=CLIENT; update tableName=CLIENT; update tableName=CLIENT		\N	4.33.0	\N	\N	3250785888
1.3.0	bburke@redhat.com	META-INF/jpa-changelog-1.3.0.xml	2025-11-15 20:53:29.968414	10	EXECUTED	9:18593702353128d53111f9b1ff0b82b8	delete tableName=CLIENT_SESSION_ROLE; delete tableName=CLIENT_SESSION_PROT_MAPPER; delete tableName=CLIENT_SESSION_NOTE; delete tableName=CLIENT_SESSION; delete tableName=USER_SESSION_NOTE; delete tableName=USER_SESSION; createTable tableName=ADMI...		\N	4.33.0	\N	\N	3250785888
1.4.0	bburke@redhat.com	META-INF/jpa-changelog-1.4.0.xml	2025-11-15 20:53:30.119968	11	EXECUTED	9:6122efe5f090e41a85c0f1c9e52cbb62	delete tableName=CLIENT_SESSION_AUTH_STATUS; delete tableName=CLIENT_SESSION_ROLE; delete tableName=CLIENT_SESSION_PROT_MAPPER; delete tableName=CLIENT_SESSION_NOTE; delete tableName=CLIENT_SESSION; delete tableName=USER_SESSION_NOTE; delete table...		\N	4.33.0	\N	\N	3250785888
1.4.0	bburke@redhat.com	META-INF/db2-jpa-changelog-1.4.0.xml	2025-11-15 20:53:30.129274	12	MARK_RAN	9:e1ff28bf7568451453f844c5d54bb0b5	delete tableName=CLIENT_SESSION_AUTH_STATUS; delete tableName=CLIENT_SESSION_ROLE; delete tableName=CLIENT_SESSION_PROT_MAPPER; delete tableName=CLIENT_SESSION_NOTE; delete tableName=CLIENT_SESSION; delete tableName=USER_SESSION_NOTE; delete table...		\N	4.33.0	\N	\N	3250785888
1.5.0	bburke@redhat.com	META-INF/jpa-changelog-1.5.0.xml	2025-11-15 20:53:30.1835	13	EXECUTED	9:7af32cd8957fbc069f796b61217483fd	delete tableName=CLIENT_SESSION_AUTH_STATUS; delete tableName=CLIENT_SESSION_ROLE; delete tableName=CLIENT_SESSION_PROT_MAPPER; delete tableName=CLIENT_SESSION_NOTE; delete tableName=CLIENT_SESSION; delete tableName=USER_SESSION_NOTE; delete table...		\N	4.33.0	\N	\N	3250785888
1.6.1_from15	mposolda@redhat.com	META-INF/jpa-changelog-1.6.1.xml	2025-11-15 20:53:30.25388	14	EXECUTED	9:6005e15e84714cd83226bf7879f54190	addColumn tableName=REALM; addColumn tableName=KEYCLOAK_ROLE; addColumn tableName=CLIENT; createTable tableName=OFFLINE_USER_SESSION; createTable tableName=OFFLINE_CLIENT_SESSION; addPrimaryKey constraintName=CONSTRAINT_OFFL_US_SES_PK2, tableName=...		\N	4.33.0	\N	\N	3250785888
1.6.1_from16-pre	mposolda@redhat.com	META-INF/jpa-changelog-1.6.1.xml	2025-11-15 20:53:30.259539	15	MARK_RAN	9:bf656f5a2b055d07f314431cae76f06c	delete tableName=OFFLINE_CLIENT_SESSION; delete tableName=OFFLINE_USER_SESSION		\N	4.33.0	\N	\N	3250785888
1.6.1_from16	mposolda@redhat.com	META-INF/jpa-changelog-1.6.1.xml	2025-11-15 20:53:30.267964	16	MARK_RAN	9:f8dadc9284440469dcf71e25ca6ab99b	dropPrimaryKey constraintName=CONSTRAINT_OFFLINE_US_SES_PK, tableName=OFFLINE_USER_SESSION; dropPrimaryKey constraintName=CONSTRAINT_OFFLINE_CL_SES_PK, tableName=OFFLINE_CLIENT_SESSION; addColumn tableName=OFFLINE_USER_SESSION; update tableName=OF...		\N	4.33.0	\N	\N	3250785888
1.6.1	mposolda@redhat.com	META-INF/jpa-changelog-1.6.1.xml	2025-11-15 20:53:30.277465	17	EXECUTED	9:d41d8cd98f00b204e9800998ecf8427e	empty		\N	4.33.0	\N	\N	3250785888
1.7.0	bburke@redhat.com	META-INF/jpa-changelog-1.7.0.xml	2025-11-15 20:53:30.405036	18	EXECUTED	9:3368ff0be4c2855ee2dd9ca813b38d8e	createTable tableName=KEYCLOAK_GROUP; createTable tableName=GROUP_ROLE_MAPPING; createTable tableName=GROUP_ATTRIBUTE; createTable tableName=USER_GROUP_MEMBERSHIP; createTable tableName=REALM_DEFAULT_GROUPS; addColumn tableName=IDENTITY_PROVIDER; ...		\N	4.33.0	\N	\N	3250785888
1.8.0	mposolda@redhat.com	META-INF/jpa-changelog-1.8.0.xml	2025-11-15 20:53:30.537404	19	EXECUTED	9:8ac2fb5dd030b24c0570a763ed75ed20	addColumn tableName=IDENTITY_PROVIDER; createTable tableName=CLIENT_TEMPLATE; createTable tableName=CLIENT_TEMPLATE_ATTRIBUTES; createTable tableName=TEMPLATE_SCOPE_MAPPING; dropNotNullConstraint columnName=CLIENT_ID, tableName=PROTOCOL_MAPPER; ad...		\N	4.33.0	\N	\N	3250785888
1.8.0-2	keycloak	META-INF/jpa-changelog-1.8.0.xml	2025-11-15 20:53:30.557398	20	EXECUTED	9:f91ddca9b19743db60e3057679810e6c	dropDefaultValue columnName=ALGORITHM, tableName=CREDENTIAL; update tableName=CREDENTIAL		\N	4.33.0	\N	\N	3250785888
22.0.5-24031	keycloak	META-INF/jpa-changelog-22.0.0.xml	2025-11-15 20:53:39.83665	119	MARK_RAN	9:a60d2d7b315ec2d3eba9e2f145f9df28	customChange		\N	4.33.0	\N	\N	3250785888
1.8.0	mposolda@redhat.com	META-INF/db2-jpa-changelog-1.8.0.xml	2025-11-15 20:53:30.565712	21	MARK_RAN	9:831e82914316dc8a57dc09d755f23c51	addColumn tableName=IDENTITY_PROVIDER; createTable tableName=CLIENT_TEMPLATE; createTable tableName=CLIENT_TEMPLATE_ATTRIBUTES; createTable tableName=TEMPLATE_SCOPE_MAPPING; dropNotNullConstraint columnName=CLIENT_ID, tableName=PROTOCOL_MAPPER; ad...		\N	4.33.0	\N	\N	3250785888
1.8.0-2	keycloak	META-INF/db2-jpa-changelog-1.8.0.xml	2025-11-15 20:53:30.577305	22	MARK_RAN	9:f91ddca9b19743db60e3057679810e6c	dropDefaultValue columnName=ALGORITHM, tableName=CREDENTIAL; update tableName=CREDENTIAL		\N	4.33.0	\N	\N	3250785888
1.9.0	mposolda@redhat.com	META-INF/jpa-changelog-1.9.0.xml	2025-11-15 20:53:30.790134	23	EXECUTED	9:bc3d0f9e823a69dc21e23e94c7a94bb1	update tableName=REALM; update tableName=REALM; update tableName=REALM; update tableName=REALM; update tableName=CREDENTIAL; update tableName=CREDENTIAL; update tableName=CREDENTIAL; update tableName=REALM; update tableName=REALM; customChange; dr...		\N	4.33.0	\N	\N	3250785888
1.9.1	keycloak	META-INF/jpa-changelog-1.9.1.xml	2025-11-15 20:53:30.809969	24	EXECUTED	9:c9999da42f543575ab790e76439a2679	modifyDataType columnName=PRIVATE_KEY, tableName=REALM; modifyDataType columnName=PUBLIC_KEY, tableName=REALM; modifyDataType columnName=CERTIFICATE, tableName=REALM		\N	4.33.0	\N	\N	3250785888
1.9.1	keycloak	META-INF/db2-jpa-changelog-1.9.1.xml	2025-11-15 20:53:30.81576	25	MARK_RAN	9:0d6c65c6f58732d81569e77b10ba301d	modifyDataType columnName=PRIVATE_KEY, tableName=REALM; modifyDataType columnName=CERTIFICATE, tableName=REALM		\N	4.33.0	\N	\N	3250785888
1.9.2	keycloak	META-INF/jpa-changelog-1.9.2.xml	2025-11-15 20:53:32.199525	26	EXECUTED	9:fc576660fc016ae53d2d4778d84d86d0	createIndex indexName=IDX_USER_EMAIL, tableName=USER_ENTITY; createIndex indexName=IDX_USER_ROLE_MAPPING, tableName=USER_ROLE_MAPPING; createIndex indexName=IDX_USER_GROUP_MAPPING, tableName=USER_GROUP_MEMBERSHIP; createIndex indexName=IDX_USER_CO...		\N	4.33.0	\N	\N	3250785888
authz-2.0.0	psilva@redhat.com	META-INF/jpa-changelog-authz-2.0.0.xml	2025-11-15 20:53:32.44498	27	EXECUTED	9:43ed6b0da89ff77206289e87eaa9c024	createTable tableName=RESOURCE_SERVER; addPrimaryKey constraintName=CONSTRAINT_FARS, tableName=RESOURCE_SERVER; addUniqueConstraint constraintName=UK_AU8TT6T700S9V50BU18WS5HA6, tableName=RESOURCE_SERVER; createTable tableName=RESOURCE_SERVER_RESOU...		\N	4.33.0	\N	\N	3250785888
authz-2.5.1	psilva@redhat.com	META-INF/jpa-changelog-authz-2.5.1.xml	2025-11-15 20:53:32.459043	28	EXECUTED	9:44bae577f551b3738740281eceb4ea70	update tableName=RESOURCE_SERVER_POLICY		\N	4.33.0	\N	\N	3250785888
2.1.0-KEYCLOAK-5461	bburke@redhat.com	META-INF/jpa-changelog-2.1.0.xml	2025-11-15 20:53:32.662515	29	EXECUTED	9:bd88e1f833df0420b01e114533aee5e8	createTable tableName=BROKER_LINK; createTable tableName=FED_USER_ATTRIBUTE; createTable tableName=FED_USER_CONSENT; createTable tableName=FED_USER_CONSENT_ROLE; createTable tableName=FED_USER_CONSENT_PROT_MAPPER; createTable tableName=FED_USER_CR...		\N	4.33.0	\N	\N	3250785888
2.2.0	bburke@redhat.com	META-INF/jpa-changelog-2.2.0.xml	2025-11-15 20:53:32.702694	30	EXECUTED	9:a7022af5267f019d020edfe316ef4371	addColumn tableName=ADMIN_EVENT_ENTITY; createTable tableName=CREDENTIAL_ATTRIBUTE; createTable tableName=FED_CREDENTIAL_ATTRIBUTE; modifyDataType columnName=VALUE, tableName=CREDENTIAL; addForeignKeyConstraint baseTableName=FED_CREDENTIAL_ATTRIBU...		\N	4.33.0	\N	\N	3250785888
2.3.0	bburke@redhat.com	META-INF/jpa-changelog-2.3.0.xml	2025-11-15 20:53:32.755783	31	EXECUTED	9:fc155c394040654d6a79227e56f5e25a	createTable tableName=FEDERATED_USER; addPrimaryKey constraintName=CONSTR_FEDERATED_USER, tableName=FEDERATED_USER; dropDefaultValue columnName=TOTP, tableName=USER_ENTITY; dropColumn columnName=TOTP, tableName=USER_ENTITY; addColumn tableName=IDE...		\N	4.33.0	\N	\N	3250785888
2.4.0	bburke@redhat.com	META-INF/jpa-changelog-2.4.0.xml	2025-11-15 20:53:32.766855	32	EXECUTED	9:eac4ffb2a14795e5dc7b426063e54d88	customChange		\N	4.33.0	\N	\N	3250785888
2.5.0	bburke@redhat.com	META-INF/jpa-changelog-2.5.0.xml	2025-11-15 20:53:32.78655	33	EXECUTED	9:54937c05672568c4c64fc9524c1e9462	customChange; modifyDataType columnName=USER_ID, tableName=OFFLINE_USER_SESSION		\N	4.33.0	\N	\N	3250785888
2.5.0-unicode-oracle	hmlnarik@redhat.com	META-INF/jpa-changelog-2.5.0.xml	2025-11-15 20:53:32.79385	34	MARK_RAN	9:f9753208029f582525ed12011a19d054	modifyDataType columnName=DESCRIPTION, tableName=AUTHENTICATION_FLOW; modifyDataType columnName=DESCRIPTION, tableName=CLIENT_TEMPLATE; modifyDataType columnName=DESCRIPTION, tableName=RESOURCE_SERVER_POLICY; modifyDataType columnName=DESCRIPTION,...		\N	4.33.0	\N	\N	3250785888
2.5.0-unicode-other-dbs	hmlnarik@redhat.com	META-INF/jpa-changelog-2.5.0.xml	2025-11-15 20:53:32.861869	35	EXECUTED	9:33d72168746f81f98ae3a1e8e0ca3554	modifyDataType columnName=DESCRIPTION, tableName=AUTHENTICATION_FLOW; modifyDataType columnName=DESCRIPTION, tableName=CLIENT_TEMPLATE; modifyDataType columnName=DESCRIPTION, tableName=RESOURCE_SERVER_POLICY; modifyDataType columnName=DESCRIPTION,...		\N	4.33.0	\N	\N	3250785888
2.5.0-duplicate-email-support	slawomir@dabek.name	META-INF/jpa-changelog-2.5.0.xml	2025-11-15 20:53:32.875789	36	EXECUTED	9:61b6d3d7a4c0e0024b0c839da283da0c	addColumn tableName=REALM		\N	4.33.0	\N	\N	3250785888
2.5.0-unique-group-names	hmlnarik@redhat.com	META-INF/jpa-changelog-2.5.0.xml	2025-11-15 20:53:32.895103	37	EXECUTED	9:8dcac7bdf7378e7d823cdfddebf72fda	addUniqueConstraint constraintName=SIBLING_NAMES, tableName=KEYCLOAK_GROUP		\N	4.33.0	\N	\N	3250785888
2.5.1	bburke@redhat.com	META-INF/jpa-changelog-2.5.1.xml	2025-11-15 20:53:32.90583	38	EXECUTED	9:a2b870802540cb3faa72098db5388af3	addColumn tableName=FED_USER_CONSENT		\N	4.33.0	\N	\N	3250785888
3.0.0	bburke@redhat.com	META-INF/jpa-changelog-3.0.0.xml	2025-11-15 20:53:32.91588	39	EXECUTED	9:132a67499ba24bcc54fb5cbdcfe7e4c0	addColumn tableName=IDENTITY_PROVIDER		\N	4.33.0	\N	\N	3250785888
3.2.0-fix	keycloak	META-INF/jpa-changelog-3.2.0.xml	2025-11-15 20:53:32.920458	40	MARK_RAN	9:938f894c032f5430f2b0fafb1a243462	addNotNullConstraint columnName=REALM_ID, tableName=CLIENT_INITIAL_ACCESS		\N	4.33.0	\N	\N	3250785888
3.2.0-fix-with-keycloak-5416	keycloak	META-INF/jpa-changelog-3.2.0.xml	2025-11-15 20:53:32.925725	41	MARK_RAN	9:845c332ff1874dc5d35974b0babf3006	dropIndex indexName=IDX_CLIENT_INIT_ACC_REALM, tableName=CLIENT_INITIAL_ACCESS; addNotNullConstraint columnName=REALM_ID, tableName=CLIENT_INITIAL_ACCESS; createIndex indexName=IDX_CLIENT_INIT_ACC_REALM, tableName=CLIENT_INITIAL_ACCESS		\N	4.33.0	\N	\N	3250785888
3.2.0-fix-offline-sessions	hmlnarik	META-INF/jpa-changelog-3.2.0.xml	2025-11-15 20:53:32.938646	42	EXECUTED	9:fc86359c079781adc577c5a217e4d04c	customChange		\N	4.33.0	\N	\N	3250785888
3.2.0-fixed	keycloak	META-INF/jpa-changelog-3.2.0.xml	2025-11-15 20:53:36.369167	43	EXECUTED	9:59a64800e3c0d09b825f8a3b444fa8f4	addColumn tableName=REALM; dropPrimaryKey constraintName=CONSTRAINT_OFFL_CL_SES_PK2, tableName=OFFLINE_CLIENT_SESSION; dropColumn columnName=CLIENT_SESSION_ID, tableName=OFFLINE_CLIENT_SESSION; addPrimaryKey constraintName=CONSTRAINT_OFFL_CL_SES_P...		\N	4.33.0	\N	\N	3250785888
3.3.0	keycloak	META-INF/jpa-changelog-3.3.0.xml	2025-11-15 20:53:36.379536	44	EXECUTED	9:d48d6da5c6ccf667807f633fe489ce88	addColumn tableName=USER_ENTITY		\N	4.33.0	\N	\N	3250785888
authz-3.4.0.CR1-resource-server-pk-change-part1	glavoie@gmail.com	META-INF/jpa-changelog-authz-3.4.0.CR1.xml	2025-11-15 20:53:36.390251	45	EXECUTED	9:dde36f7973e80d71fceee683bc5d2951	addColumn tableName=RESOURCE_SERVER_POLICY; addColumn tableName=RESOURCE_SERVER_RESOURCE; addColumn tableName=RESOURCE_SERVER_SCOPE		\N	4.33.0	\N	\N	3250785888
authz-3.4.0.CR1-resource-server-pk-change-part2-KEYCLOAK-6095	hmlnarik@redhat.com	META-INF/jpa-changelog-authz-3.4.0.CR1.xml	2025-11-15 20:53:36.399011	46	EXECUTED	9:b855e9b0a406b34fa323235a0cf4f640	customChange		\N	4.33.0	\N	\N	3250785888
authz-3.4.0.CR1-resource-server-pk-change-part3-fixed	glavoie@gmail.com	META-INF/jpa-changelog-authz-3.4.0.CR1.xml	2025-11-15 20:53:36.402977	47	MARK_RAN	9:51abbacd7b416c50c4421a8cabf7927e	dropIndex indexName=IDX_RES_SERV_POL_RES_SERV, tableName=RESOURCE_SERVER_POLICY; dropIndex indexName=IDX_RES_SRV_RES_RES_SRV, tableName=RESOURCE_SERVER_RESOURCE; dropIndex indexName=IDX_RES_SRV_SCOPE_RES_SRV, tableName=RESOURCE_SERVER_SCOPE		\N	4.33.0	\N	\N	3250785888
authz-3.4.0.CR1-resource-server-pk-change-part3-fixed-nodropindex	glavoie@gmail.com	META-INF/jpa-changelog-authz-3.4.0.CR1.xml	2025-11-15 20:53:36.611988	48	EXECUTED	9:bdc99e567b3398bac83263d375aad143	addNotNullConstraint columnName=RESOURCE_SERVER_CLIENT_ID, tableName=RESOURCE_SERVER_POLICY; addNotNullConstraint columnName=RESOURCE_SERVER_CLIENT_ID, tableName=RESOURCE_SERVER_RESOURCE; addNotNullConstraint columnName=RESOURCE_SERVER_CLIENT_ID, ...		\N	4.33.0	\N	\N	3250785888
authn-3.4.0.CR1-refresh-token-max-reuse	glavoie@gmail.com	META-INF/jpa-changelog-authz-3.4.0.CR1.xml	2025-11-15 20:53:36.62204	49	EXECUTED	9:d198654156881c46bfba39abd7769e69	addColumn tableName=REALM		\N	4.33.0	\N	\N	3250785888
3.4.0	keycloak	META-INF/jpa-changelog-3.4.0.xml	2025-11-15 20:53:36.725792	50	EXECUTED	9:cfdd8736332ccdd72c5256ccb42335db	addPrimaryKey constraintName=CONSTRAINT_REALM_DEFAULT_ROLES, tableName=REALM_DEFAULT_ROLES; addPrimaryKey constraintName=CONSTRAINT_COMPOSITE_ROLE, tableName=COMPOSITE_ROLE; addPrimaryKey constraintName=CONSTR_REALM_DEFAULT_GROUPS, tableName=REALM...		\N	4.33.0	\N	\N	3250785888
3.4.0-KEYCLOAK-5230	hmlnarik@redhat.com	META-INF/jpa-changelog-3.4.0.xml	2025-11-15 20:53:37.200594	51	EXECUTED	9:7c84de3d9bd84d7f077607c1a4dcb714	createIndex indexName=IDX_FU_ATTRIBUTE, tableName=FED_USER_ATTRIBUTE; createIndex indexName=IDX_FU_CONSENT, tableName=FED_USER_CONSENT; createIndex indexName=IDX_FU_CONSENT_RU, tableName=FED_USER_CONSENT; createIndex indexName=IDX_FU_CREDENTIAL, t...		\N	4.33.0	\N	\N	3250785888
3.4.1	psilva@redhat.com	META-INF/jpa-changelog-3.4.1.xml	2025-11-15 20:53:37.209511	52	EXECUTED	9:5a6bb36cbefb6a9d6928452c0852af2d	modifyDataType columnName=VALUE, tableName=CLIENT_ATTRIBUTES		\N	4.33.0	\N	\N	3250785888
3.4.2	keycloak	META-INF/jpa-changelog-3.4.2.xml	2025-11-15 20:53:37.215691	53	EXECUTED	9:8f23e334dbc59f82e0a328373ca6ced0	update tableName=REALM		\N	4.33.0	\N	\N	3250785888
3.4.2-KEYCLOAK-5172	mkanis@redhat.com	META-INF/jpa-changelog-3.4.2.xml	2025-11-15 20:53:37.221673	54	EXECUTED	9:9156214268f09d970cdf0e1564d866af	update tableName=CLIENT		\N	4.33.0	\N	\N	3250785888
4.0.0-KEYCLOAK-6335	bburke@redhat.com	META-INF/jpa-changelog-4.0.0.xml	2025-11-15 20:53:37.23811	55	EXECUTED	9:db806613b1ed154826c02610b7dbdf74	createTable tableName=CLIENT_AUTH_FLOW_BINDINGS; addPrimaryKey constraintName=C_CLI_FLOW_BIND, tableName=CLIENT_AUTH_FLOW_BINDINGS		\N	4.33.0	\N	\N	3250785888
4.0.0-CLEANUP-UNUSED-TABLE	bburke@redhat.com	META-INF/jpa-changelog-4.0.0.xml	2025-11-15 20:53:37.247976	56	EXECUTED	9:229a041fb72d5beac76bb94a5fa709de	dropTable tableName=CLIENT_IDENTITY_PROV_MAPPING		\N	4.33.0	\N	\N	3250785888
4.0.0-KEYCLOAK-6228	bburke@redhat.com	META-INF/jpa-changelog-4.0.0.xml	2025-11-15 20:53:37.330841	57	EXECUTED	9:079899dade9c1e683f26b2aa9ca6ff04	dropUniqueConstraint constraintName=UK_JKUWUVD56ONTGSUHOGM8UEWRT, tableName=USER_CONSENT; dropNotNullConstraint columnName=CLIENT_ID, tableName=USER_CONSENT; addColumn tableName=USER_CONSENT; addUniqueConstraint constraintName=UK_JKUWUVD56ONTGSUHO...		\N	4.33.0	\N	\N	3250785888
4.0.0-KEYCLOAK-5579-fixed	mposolda@redhat.com	META-INF/jpa-changelog-4.0.0.xml	2025-11-15 20:53:37.925625	58	EXECUTED	9:139b79bcbbfe903bb1c2d2a4dbf001d9	dropForeignKeyConstraint baseTableName=CLIENT_TEMPLATE_ATTRIBUTES, constraintName=FK_CL_TEMPL_ATTR_TEMPL; renameTable newTableName=CLIENT_SCOPE_ATTRIBUTES, oldTableName=CLIENT_TEMPLATE_ATTRIBUTES; renameColumn newColumnName=SCOPE_ID, oldColumnName...		\N	4.33.0	\N	\N	3250785888
authz-4.0.0.CR1	psilva@redhat.com	META-INF/jpa-changelog-authz-4.0.0.CR1.xml	2025-11-15 20:53:37.986028	59	EXECUTED	9:b55738ad889860c625ba2bf483495a04	createTable tableName=RESOURCE_SERVER_PERM_TICKET; addPrimaryKey constraintName=CONSTRAINT_FAPMT, tableName=RESOURCE_SERVER_PERM_TICKET; addForeignKeyConstraint baseTableName=RESOURCE_SERVER_PERM_TICKET, constraintName=FK_FRSRHO213XCX4WNKOG82SSPMT...		\N	4.33.0	\N	\N	3250785888
authz-4.0.0.Beta3	psilva@redhat.com	META-INF/jpa-changelog-authz-4.0.0.Beta3.xml	2025-11-15 20:53:38.00158	60	EXECUTED	9:e0057eac39aa8fc8e09ac6cfa4ae15fe	addColumn tableName=RESOURCE_SERVER_POLICY; addColumn tableName=RESOURCE_SERVER_PERM_TICKET; addForeignKeyConstraint baseTableName=RESOURCE_SERVER_PERM_TICKET, constraintName=FK_FRSRPO2128CX4WNKOG82SSRFY, referencedTableName=RESOURCE_SERVER_POLICY		\N	4.33.0	\N	\N	3250785888
authz-4.2.0.Final	mhajas@redhat.com	META-INF/jpa-changelog-authz-4.2.0.Final.xml	2025-11-15 20:53:38.022212	61	EXECUTED	9:42a33806f3a0443fe0e7feeec821326c	createTable tableName=RESOURCE_URIS; addForeignKeyConstraint baseTableName=RESOURCE_URIS, constraintName=FK_RESOURCE_SERVER_URIS, referencedTableName=RESOURCE_SERVER_RESOURCE; customChange; dropColumn columnName=URI, tableName=RESOURCE_SERVER_RESO...		\N	4.33.0	\N	\N	3250785888
authz-4.2.0.Final-KEYCLOAK-9944	hmlnarik@redhat.com	META-INF/jpa-changelog-authz-4.2.0.Final.xml	2025-11-15 20:53:38.038279	62	EXECUTED	9:9968206fca46eecc1f51db9c024bfe56	addPrimaryKey constraintName=CONSTRAINT_RESOUR_URIS_PK, tableName=RESOURCE_URIS		\N	4.33.0	\N	\N	3250785888
4.2.0-KEYCLOAK-6313	wadahiro@gmail.com	META-INF/jpa-changelog-4.2.0.xml	2025-11-15 20:53:38.049336	63	EXECUTED	9:92143a6daea0a3f3b8f598c97ce55c3d	addColumn tableName=REQUIRED_ACTION_PROVIDER		\N	4.33.0	\N	\N	3250785888
4.3.0-KEYCLOAK-7984	wadahiro@gmail.com	META-INF/jpa-changelog-4.3.0.xml	2025-11-15 20:53:38.056073	64	EXECUTED	9:82bab26a27195d889fb0429003b18f40	update tableName=REQUIRED_ACTION_PROVIDER		\N	4.33.0	\N	\N	3250785888
4.6.0-KEYCLOAK-7950	psilva@redhat.com	META-INF/jpa-changelog-4.6.0.xml	2025-11-15 20:53:38.062467	65	EXECUTED	9:e590c88ddc0b38b0ae4249bbfcb5abc3	update tableName=RESOURCE_SERVER_RESOURCE		\N	4.33.0	\N	\N	3250785888
4.6.0-KEYCLOAK-8377	keycloak	META-INF/jpa-changelog-4.6.0.xml	2025-11-15 20:53:38.165399	66	EXECUTED	9:5c1f475536118dbdc38d5d7977950cc0	createTable tableName=ROLE_ATTRIBUTE; addPrimaryKey constraintName=CONSTRAINT_ROLE_ATTRIBUTE_PK, tableName=ROLE_ATTRIBUTE; addForeignKeyConstraint baseTableName=ROLE_ATTRIBUTE, constraintName=FK_ROLE_ATTRIBUTE_ID, referencedTableName=KEYCLOAK_ROLE...		\N	4.33.0	\N	\N	3250785888
4.6.0-KEYCLOAK-8555	gideonray@gmail.com	META-INF/jpa-changelog-4.6.0.xml	2025-11-15 20:53:38.250392	67	EXECUTED	9:e7c9f5f9c4d67ccbbcc215440c718a17	createIndex indexName=IDX_COMPONENT_PROVIDER_TYPE, tableName=COMPONENT		\N	4.33.0	\N	\N	3250785888
4.7.0-KEYCLOAK-1267	sguilhen@redhat.com	META-INF/jpa-changelog-4.7.0.xml	2025-11-15 20:53:38.262198	68	EXECUTED	9:88e0bfdda924690d6f4e430c53447dd5	addColumn tableName=REALM		\N	4.33.0	\N	\N	3250785888
4.7.0-KEYCLOAK-7275	keycloak	META-INF/jpa-changelog-4.7.0.xml	2025-11-15 20:53:38.356205	69	EXECUTED	9:f53177f137e1c46b6a88c59ec1cb5218	renameColumn newColumnName=CREATED_ON, oldColumnName=LAST_SESSION_REFRESH, tableName=OFFLINE_USER_SESSION; addNotNullConstraint columnName=CREATED_ON, tableName=OFFLINE_USER_SESSION; addColumn tableName=OFFLINE_USER_SESSION; customChange; createIn...		\N	4.33.0	\N	\N	3250785888
4.8.0-KEYCLOAK-8835	sguilhen@redhat.com	META-INF/jpa-changelog-4.8.0.xml	2025-11-15 20:53:38.369464	70	EXECUTED	9:a74d33da4dc42a37ec27121580d1459f	addNotNullConstraint columnName=SSO_MAX_LIFESPAN_REMEMBER_ME, tableName=REALM; addNotNullConstraint columnName=SSO_IDLE_TIMEOUT_REMEMBER_ME, tableName=REALM		\N	4.33.0	\N	\N	3250785888
authz-7.0.0-KEYCLOAK-10443	psilva@redhat.com	META-INF/jpa-changelog-authz-7.0.0.xml	2025-11-15 20:53:38.380118	71	EXECUTED	9:fd4ade7b90c3b67fae0bfcfcb42dfb5f	addColumn tableName=RESOURCE_SERVER		\N	4.33.0	\N	\N	3250785888
8.0.0-adding-credential-columns	keycloak	META-INF/jpa-changelog-8.0.0.xml	2025-11-15 20:53:38.397115	72	EXECUTED	9:aa072ad090bbba210d8f18781b8cebf4	addColumn tableName=CREDENTIAL; addColumn tableName=FED_USER_CREDENTIAL		\N	4.33.0	\N	\N	3250785888
8.0.0-updating-credential-data-not-oracle-fixed	keycloak	META-INF/jpa-changelog-8.0.0.xml	2025-11-15 20:53:38.414222	73	EXECUTED	9:1ae6be29bab7c2aa376f6983b932be37	update tableName=CREDENTIAL; update tableName=CREDENTIAL; update tableName=CREDENTIAL; update tableName=FED_USER_CREDENTIAL; update tableName=FED_USER_CREDENTIAL; update tableName=FED_USER_CREDENTIAL		\N	4.33.0	\N	\N	3250785888
8.0.0-updating-credential-data-oracle-fixed	keycloak	META-INF/jpa-changelog-8.0.0.xml	2025-11-15 20:53:38.419669	74	MARK_RAN	9:14706f286953fc9a25286dbd8fb30d97	update tableName=CREDENTIAL; update tableName=CREDENTIAL; update tableName=CREDENTIAL; update tableName=FED_USER_CREDENTIAL; update tableName=FED_USER_CREDENTIAL; update tableName=FED_USER_CREDENTIAL		\N	4.33.0	\N	\N	3250785888
8.0.0-credential-cleanup-fixed	keycloak	META-INF/jpa-changelog-8.0.0.xml	2025-11-15 20:53:38.457903	75	EXECUTED	9:2b9cc12779be32c5b40e2e67711a218b	dropDefaultValue columnName=COUNTER, tableName=CREDENTIAL; dropDefaultValue columnName=DIGITS, tableName=CREDENTIAL; dropDefaultValue columnName=PERIOD, tableName=CREDENTIAL; dropDefaultValue columnName=ALGORITHM, tableName=CREDENTIAL; dropColumn ...		\N	4.33.0	\N	\N	3250785888
8.0.0-resource-tag-support	keycloak	META-INF/jpa-changelog-8.0.0.xml	2025-11-15 20:53:38.524652	76	EXECUTED	9:91fa186ce7a5af127a2d7a91ee083cc5	addColumn tableName=MIGRATION_MODEL; createIndex indexName=IDX_UPDATE_TIME, tableName=MIGRATION_MODEL		\N	4.33.0	\N	\N	3250785888
9.0.0-always-display-client	keycloak	META-INF/jpa-changelog-9.0.0.xml	2025-11-15 20:53:38.53459	77	EXECUTED	9:6335e5c94e83a2639ccd68dd24e2e5ad	addColumn tableName=CLIENT		\N	4.33.0	\N	\N	3250785888
9.0.0-drop-constraints-for-column-increase	keycloak	META-INF/jpa-changelog-9.0.0.xml	2025-11-15 20:53:38.538967	78	MARK_RAN	9:6bdb5658951e028bfe16fa0a8228b530	dropUniqueConstraint constraintName=UK_FRSR6T700S9V50BU18WS5PMT, tableName=RESOURCE_SERVER_PERM_TICKET; dropUniqueConstraint constraintName=UK_FRSR6T700S9V50BU18WS5HA6, tableName=RESOURCE_SERVER_RESOURCE; dropPrimaryKey constraintName=CONSTRAINT_O...		\N	4.33.0	\N	\N	3250785888
9.0.0-increase-column-size-federated-fk	keycloak	META-INF/jpa-changelog-9.0.0.xml	2025-11-15 20:53:38.575011	79	EXECUTED	9:d5bc15a64117ccad481ce8792d4c608f	modifyDataType columnName=CLIENT_ID, tableName=FED_USER_CONSENT; modifyDataType columnName=CLIENT_REALM_CONSTRAINT, tableName=KEYCLOAK_ROLE; modifyDataType columnName=OWNER, tableName=RESOURCE_SERVER_POLICY; modifyDataType columnName=CLIENT_ID, ta...		\N	4.33.0	\N	\N	3250785888
9.0.0-recreate-constraints-after-column-increase	keycloak	META-INF/jpa-changelog-9.0.0.xml	2025-11-15 20:53:38.580389	80	MARK_RAN	9:077cba51999515f4d3e7ad5619ab592c	addNotNullConstraint columnName=CLIENT_ID, tableName=OFFLINE_CLIENT_SESSION; addNotNullConstraint columnName=OWNER, tableName=RESOURCE_SERVER_PERM_TICKET; addNotNullConstraint columnName=REQUESTER, tableName=RESOURCE_SERVER_PERM_TICKET; addNotNull...		\N	4.33.0	\N	\N	3250785888
9.0.1-add-index-to-client.client_id	keycloak	META-INF/jpa-changelog-9.0.1.xml	2025-11-15 20:53:38.639628	81	EXECUTED	9:be969f08a163bf47c6b9e9ead8ac2afb	createIndex indexName=IDX_CLIENT_ID, tableName=CLIENT		\N	4.33.0	\N	\N	3250785888
9.0.1-KEYCLOAK-12579-drop-constraints	keycloak	META-INF/jpa-changelog-9.0.1.xml	2025-11-15 20:53:38.644242	82	MARK_RAN	9:6d3bb4408ba5a72f39bd8a0b301ec6e3	dropUniqueConstraint constraintName=SIBLING_NAMES, tableName=KEYCLOAK_GROUP		\N	4.33.0	\N	\N	3250785888
9.0.1-KEYCLOAK-12579-add-not-null-constraint	keycloak	META-INF/jpa-changelog-9.0.1.xml	2025-11-15 20:53:38.655908	83	EXECUTED	9:966bda61e46bebf3cc39518fbed52fa7	addNotNullConstraint columnName=PARENT_GROUP, tableName=KEYCLOAK_GROUP		\N	4.33.0	\N	\N	3250785888
9.0.1-KEYCLOAK-12579-recreate-constraints	keycloak	META-INF/jpa-changelog-9.0.1.xml	2025-11-15 20:53:38.660516	84	MARK_RAN	9:8dcac7bdf7378e7d823cdfddebf72fda	addUniqueConstraint constraintName=SIBLING_NAMES, tableName=KEYCLOAK_GROUP		\N	4.33.0	\N	\N	3250785888
9.0.1-add-index-to-events	keycloak	META-INF/jpa-changelog-9.0.1.xml	2025-11-15 20:53:38.717947	85	EXECUTED	9:7d93d602352a30c0c317e6a609b56599	createIndex indexName=IDX_EVENT_TIME, tableName=EVENT_ENTITY		\N	4.33.0	\N	\N	3250785888
map-remove-ri	keycloak	META-INF/jpa-changelog-11.0.0.xml	2025-11-15 20:53:38.730129	86	EXECUTED	9:71c5969e6cdd8d7b6f47cebc86d37627	dropForeignKeyConstraint baseTableName=REALM, constraintName=FK_TRAF444KK6QRKMS7N56AIWQ5Y; dropForeignKeyConstraint baseTableName=KEYCLOAK_ROLE, constraintName=FK_KJHO5LE2C0RAL09FL8CM9WFW9		\N	4.33.0	\N	\N	3250785888
map-remove-ri	keycloak	META-INF/jpa-changelog-12.0.0.xml	2025-11-15 20:53:38.746802	87	EXECUTED	9:a9ba7d47f065f041b7da856a81762021	dropForeignKeyConstraint baseTableName=REALM_DEFAULT_GROUPS, constraintName=FK_DEF_GROUPS_GROUP; dropForeignKeyConstraint baseTableName=REALM_DEFAULT_ROLES, constraintName=FK_H4WPD7W4HSOOLNI3H0SW7BTJE; dropForeignKeyConstraint baseTableName=CLIENT...		\N	4.33.0	\N	\N	3250785888
12.1.0-add-realm-localization-table	keycloak	META-INF/jpa-changelog-12.0.0.xml	2025-11-15 20:53:38.771357	88	EXECUTED	9:fffabce2bc01e1a8f5110d5278500065	createTable tableName=REALM_LOCALIZATIONS; addPrimaryKey tableName=REALM_LOCALIZATIONS		\N	4.33.0	\N	\N	3250785888
default-roles	keycloak	META-INF/jpa-changelog-13.0.0.xml	2025-11-15 20:53:38.786078	89	EXECUTED	9:fa8a5b5445e3857f4b010bafb5009957	addColumn tableName=REALM; customChange		\N	4.33.0	\N	\N	3250785888
default-roles-cleanup	keycloak	META-INF/jpa-changelog-13.0.0.xml	2025-11-15 20:53:38.800427	90	EXECUTED	9:67ac3241df9a8582d591c5ed87125f39	dropTable tableName=REALM_DEFAULT_ROLES; dropTable tableName=CLIENT_DEFAULT_ROLES		\N	4.33.0	\N	\N	3250785888
13.0.0-KEYCLOAK-16844	keycloak	META-INF/jpa-changelog-13.0.0.xml	2025-11-15 20:53:38.863491	91	EXECUTED	9:ad1194d66c937e3ffc82386c050ba089	createIndex indexName=IDX_OFFLINE_USS_PRELOAD, tableName=OFFLINE_USER_SESSION		\N	4.33.0	\N	\N	3250785888
map-remove-ri-13.0.0	keycloak	META-INF/jpa-changelog-13.0.0.xml	2025-11-15 20:53:38.880542	92	EXECUTED	9:d9be619d94af5a2f5d07b9f003543b91	dropForeignKeyConstraint baseTableName=DEFAULT_CLIENT_SCOPE, constraintName=FK_R_DEF_CLI_SCOPE_SCOPE; dropForeignKeyConstraint baseTableName=CLIENT_SCOPE_CLIENT, constraintName=FK_C_CLI_SCOPE_SCOPE; dropForeignKeyConstraint baseTableName=CLIENT_SC...		\N	4.33.0	\N	\N	3250785888
13.0.0-KEYCLOAK-17992-drop-constraints	keycloak	META-INF/jpa-changelog-13.0.0.xml	2025-11-15 20:53:38.885348	93	MARK_RAN	9:544d201116a0fcc5a5da0925fbbc3bde	dropPrimaryKey constraintName=C_CLI_SCOPE_BIND, tableName=CLIENT_SCOPE_CLIENT; dropIndex indexName=IDX_CLSCOPE_CL, tableName=CLIENT_SCOPE_CLIENT; dropIndex indexName=IDX_CL_CLSCOPE, tableName=CLIENT_SCOPE_CLIENT		\N	4.33.0	\N	\N	3250785888
13.0.0-increase-column-size-federated	keycloak	META-INF/jpa-changelog-13.0.0.xml	2025-11-15 20:53:38.905741	94	EXECUTED	9:43c0c1055b6761b4b3e89de76d612ccf	modifyDataType columnName=CLIENT_ID, tableName=CLIENT_SCOPE_CLIENT; modifyDataType columnName=SCOPE_ID, tableName=CLIENT_SCOPE_CLIENT		\N	4.33.0	\N	\N	3250785888
13.0.0-KEYCLOAK-17992-recreate-constraints	keycloak	META-INF/jpa-changelog-13.0.0.xml	2025-11-15 20:53:38.910624	95	MARK_RAN	9:8bd711fd0330f4fe980494ca43ab1139	addNotNullConstraint columnName=CLIENT_ID, tableName=CLIENT_SCOPE_CLIENT; addNotNullConstraint columnName=SCOPE_ID, tableName=CLIENT_SCOPE_CLIENT; addPrimaryKey constraintName=C_CLI_SCOPE_BIND, tableName=CLIENT_SCOPE_CLIENT; createIndex indexName=...		\N	4.33.0	\N	\N	3250785888
json-string-accomodation-fixed	keycloak	META-INF/jpa-changelog-13.0.0.xml	2025-11-15 20:53:38.925754	96	EXECUTED	9:e07d2bc0970c348bb06fb63b1f82ddbf	addColumn tableName=REALM_ATTRIBUTE; update tableName=REALM_ATTRIBUTE; dropColumn columnName=VALUE, tableName=REALM_ATTRIBUTE; renameColumn newColumnName=VALUE, oldColumnName=VALUE_NEW, tableName=REALM_ATTRIBUTE		\N	4.33.0	\N	\N	3250785888
14.0.0-KEYCLOAK-11019	keycloak	META-INF/jpa-changelog-14.0.0.xml	2025-11-15 20:53:39.092949	97	EXECUTED	9:24fb8611e97f29989bea412aa38d12b7	createIndex indexName=IDX_OFFLINE_CSS_PRELOAD, tableName=OFFLINE_CLIENT_SESSION; createIndex indexName=IDX_OFFLINE_USS_BY_USER, tableName=OFFLINE_USER_SESSION; createIndex indexName=IDX_OFFLINE_USS_BY_USERSESS, tableName=OFFLINE_USER_SESSION		\N	4.33.0	\N	\N	3250785888
14.0.0-KEYCLOAK-18286	keycloak	META-INF/jpa-changelog-14.0.0.xml	2025-11-15 20:53:39.097852	98	MARK_RAN	9:259f89014ce2506ee84740cbf7163aa7	createIndex indexName=IDX_CLIENT_ATT_BY_NAME_VALUE, tableName=CLIENT_ATTRIBUTES		\N	4.33.0	\N	\N	3250785888
14.0.0-KEYCLOAK-18286-revert	keycloak	META-INF/jpa-changelog-14.0.0.xml	2025-11-15 20:53:39.119431	99	MARK_RAN	9:04baaf56c116ed19951cbc2cca584022	dropIndex indexName=IDX_CLIENT_ATT_BY_NAME_VALUE, tableName=CLIENT_ATTRIBUTES		\N	4.33.0	\N	\N	3250785888
14.0.0-KEYCLOAK-18286-supported-dbs	keycloak	META-INF/jpa-changelog-14.0.0.xml	2025-11-15 20:53:39.188775	100	EXECUTED	9:60ca84a0f8c94ec8c3504a5a3bc88ee8	createIndex indexName=IDX_CLIENT_ATT_BY_NAME_VALUE, tableName=CLIENT_ATTRIBUTES		\N	4.33.0	\N	\N	3250785888
14.0.0-KEYCLOAK-18286-unsupported-dbs	keycloak	META-INF/jpa-changelog-14.0.0.xml	2025-11-15 20:53:39.193751	101	MARK_RAN	9:d3d977031d431db16e2c181ce49d73e9	createIndex indexName=IDX_CLIENT_ATT_BY_NAME_VALUE, tableName=CLIENT_ATTRIBUTES		\N	4.33.0	\N	\N	3250785888
KEYCLOAK-17267-add-index-to-user-attributes	keycloak	META-INF/jpa-changelog-14.0.0.xml	2025-11-15 20:53:39.264028	102	EXECUTED	9:0b305d8d1277f3a89a0a53a659ad274c	createIndex indexName=IDX_USER_ATTRIBUTE_NAME, tableName=USER_ATTRIBUTE		\N	4.33.0	\N	\N	3250785888
KEYCLOAK-18146-add-saml-art-binding-identifier	keycloak	META-INF/jpa-changelog-14.0.0.xml	2025-11-15 20:53:39.273904	103	EXECUTED	9:2c374ad2cdfe20e2905a84c8fac48460	customChange		\N	4.33.0	\N	\N	3250785888
15.0.0-KEYCLOAK-18467	keycloak	META-INF/jpa-changelog-15.0.0.xml	2025-11-15 20:53:39.289119	104	EXECUTED	9:47a760639ac597360a8219f5b768b4de	addColumn tableName=REALM_LOCALIZATIONS; update tableName=REALM_LOCALIZATIONS; dropColumn columnName=TEXTS, tableName=REALM_LOCALIZATIONS; renameColumn newColumnName=TEXTS, oldColumnName=TEXTS_NEW, tableName=REALM_LOCALIZATIONS; addNotNullConstrai...		\N	4.33.0	\N	\N	3250785888
17.0.0-9562	keycloak	META-INF/jpa-changelog-17.0.0.xml	2025-11-15 20:53:39.362372	105	EXECUTED	9:a6272f0576727dd8cad2522335f5d99e	createIndex indexName=IDX_USER_SERVICE_ACCOUNT, tableName=USER_ENTITY		\N	4.33.0	\N	\N	3250785888
18.0.0-10625-IDX_ADMIN_EVENT_TIME	keycloak	META-INF/jpa-changelog-18.0.0.xml	2025-11-15 20:53:39.435779	106	EXECUTED	9:015479dbd691d9cc8669282f4828c41d	createIndex indexName=IDX_ADMIN_EVENT_TIME, tableName=ADMIN_EVENT_ENTITY		\N	4.33.0	\N	\N	3250785888
18.0.15-30992-index-consent	keycloak	META-INF/jpa-changelog-18.0.15.xml	2025-11-15 20:53:39.52467	107	EXECUTED	9:80071ede7a05604b1f4906f3bf3b00f0	createIndex indexName=IDX_USCONSENT_SCOPE_ID, tableName=USER_CONSENT_CLIENT_SCOPE		\N	4.33.0	\N	\N	3250785888
19.0.0-10135	keycloak	META-INF/jpa-changelog-19.0.0.xml	2025-11-15 20:53:39.536341	108	EXECUTED	9:9518e495fdd22f78ad6425cc30630221	customChange		\N	4.33.0	\N	\N	3250785888
20.0.0-12964-supported-dbs	keycloak	META-INF/jpa-changelog-20.0.0.xml	2025-11-15 20:53:39.609106	109	EXECUTED	9:e5f243877199fd96bcc842f27a1656ac	createIndex indexName=IDX_GROUP_ATT_BY_NAME_VALUE, tableName=GROUP_ATTRIBUTE		\N	4.33.0	\N	\N	3250785888
20.0.0-12964-supported-dbs-edb-migration	keycloak	META-INF/jpa-changelog-20.0.0.xml	2025-11-15 20:53:39.694056	110	EXECUTED	9:a6b18a8e38062df5793edbe064f4aecd	dropIndex indexName=IDX_GROUP_ATT_BY_NAME_VALUE, tableName=GROUP_ATTRIBUTE; createIndex indexName=IDX_GROUP_ATT_BY_NAME_VALUE, tableName=GROUP_ATTRIBUTE		\N	4.33.0	\N	\N	3250785888
20.0.0-12964-unsupported-dbs	keycloak	META-INF/jpa-changelog-20.0.0.xml	2025-11-15 20:53:39.701325	111	MARK_RAN	9:1a6fcaa85e20bdeae0a9ce49b41946a5	createIndex indexName=IDX_GROUP_ATT_BY_NAME_VALUE, tableName=GROUP_ATTRIBUTE		\N	4.33.0	\N	\N	3250785888
client-attributes-string-accomodation-fixed-pre-drop-index	keycloak	META-INF/jpa-changelog-20.0.0.xml	2025-11-15 20:53:39.714715	112	EXECUTED	9:04baaf56c116ed19951cbc2cca584022	dropIndex indexName=IDX_CLIENT_ATT_BY_NAME_VALUE, tableName=CLIENT_ATTRIBUTES		\N	4.33.0	\N	\N	3250785888
client-attributes-string-accomodation-fixed	keycloak	META-INF/jpa-changelog-20.0.0.xml	2025-11-15 20:53:39.728759	113	EXECUTED	9:3f332e13e90739ed0c35b0b25b7822ca	addColumn tableName=CLIENT_ATTRIBUTES; update tableName=CLIENT_ATTRIBUTES; dropColumn columnName=VALUE, tableName=CLIENT_ATTRIBUTES; renameColumn newColumnName=VALUE, oldColumnName=VALUE_NEW, tableName=CLIENT_ATTRIBUTES		\N	4.33.0	\N	\N	3250785888
client-attributes-string-accomodation-fixed-post-create-index	keycloak	META-INF/jpa-changelog-20.0.0.xml	2025-11-15 20:53:39.733287	114	MARK_RAN	9:bd2bd0fc7768cf0845ac96a8786fa735	createIndex indexName=IDX_CLIENT_ATT_BY_NAME_VALUE, tableName=CLIENT_ATTRIBUTES		\N	4.33.0	\N	\N	3250785888
21.0.2-17277	keycloak	META-INF/jpa-changelog-21.0.2.xml	2025-11-15 20:53:39.742938	115	EXECUTED	9:7ee1f7a3fb8f5588f171fb9a6ab623c0	customChange		\N	4.33.0	\N	\N	3250785888
21.1.0-19404	keycloak	META-INF/jpa-changelog-21.1.0.xml	2025-11-15 20:53:39.811952	116	EXECUTED	9:3d7e830b52f33676b9d64f7f2b2ea634	modifyDataType columnName=DECISION_STRATEGY, tableName=RESOURCE_SERVER_POLICY; modifyDataType columnName=LOGIC, tableName=RESOURCE_SERVER_POLICY; modifyDataType columnName=POLICY_ENFORCE_MODE, tableName=RESOURCE_SERVER		\N	4.33.0	\N	\N	3250785888
21.1.0-19404-2	keycloak	META-INF/jpa-changelog-21.1.0.xml	2025-11-15 20:53:39.821827	117	MARK_RAN	9:627d032e3ef2c06c0e1f73d2ae25c26c	addColumn tableName=RESOURCE_SERVER_POLICY; update tableName=RESOURCE_SERVER_POLICY; dropColumn columnName=DECISION_STRATEGY, tableName=RESOURCE_SERVER_POLICY; renameColumn newColumnName=DECISION_STRATEGY, oldColumnName=DECISION_STRATEGY_NEW, tabl...		\N	4.33.0	\N	\N	3250785888
22.0.0-17484-updated	keycloak	META-INF/jpa-changelog-22.0.0.xml	2025-11-15 20:53:39.832033	118	EXECUTED	9:90af0bfd30cafc17b9f4d6eccd92b8b3	customChange		\N	4.33.0	\N	\N	3250785888
23.0.0-12062	keycloak	META-INF/jpa-changelog-23.0.0.xml	2025-11-15 20:53:39.849835	120	EXECUTED	9:2168fbe728fec46ae9baf15bf80927b8	addColumn tableName=COMPONENT_CONFIG; update tableName=COMPONENT_CONFIG; dropColumn columnName=VALUE, tableName=COMPONENT_CONFIG; renameColumn newColumnName=VALUE, oldColumnName=VALUE_NEW, tableName=COMPONENT_CONFIG		\N	4.33.0	\N	\N	3250785888
23.0.0-17258	keycloak	META-INF/jpa-changelog-23.0.0.xml	2025-11-15 20:53:39.859394	121	EXECUTED	9:36506d679a83bbfda85a27ea1864dca8	addColumn tableName=EVENT_ENTITY		\N	4.33.0	\N	\N	3250785888
24.0.0-9758	keycloak	META-INF/jpa-changelog-24.0.0.xml	2025-11-15 20:53:40.074059	122	EXECUTED	9:502c557a5189f600f0f445a9b49ebbce	addColumn tableName=USER_ATTRIBUTE; addColumn tableName=FED_USER_ATTRIBUTE; createIndex indexName=USER_ATTR_LONG_VALUES, tableName=USER_ATTRIBUTE; createIndex indexName=FED_USER_ATTR_LONG_VALUES, tableName=FED_USER_ATTRIBUTE; createIndex indexName...		\N	4.33.0	\N	\N	3250785888
24.0.0-9758-2	keycloak	META-INF/jpa-changelog-24.0.0.xml	2025-11-15 20:53:40.082427	123	EXECUTED	9:bf0fdee10afdf597a987adbf291db7b2	customChange		\N	4.33.0	\N	\N	3250785888
24.0.0-26618-drop-index-if-present	keycloak	META-INF/jpa-changelog-24.0.0.xml	2025-11-15 20:53:40.094308	124	MARK_RAN	9:04baaf56c116ed19951cbc2cca584022	dropIndex indexName=IDX_CLIENT_ATT_BY_NAME_VALUE, tableName=CLIENT_ATTRIBUTES		\N	4.33.0	\N	\N	3250785888
24.0.0-26618-reindex	keycloak	META-INF/jpa-changelog-24.0.0.xml	2025-11-15 20:53:40.154163	125	EXECUTED	9:08707c0f0db1cef6b352db03a60edc7f	createIndex indexName=IDX_CLIENT_ATT_BY_NAME_VALUE, tableName=CLIENT_ATTRIBUTES		\N	4.33.0	\N	\N	3250785888
24.0.0-26618-edb-migration	keycloak	META-INF/jpa-changelog-24.0.0.xml	2025-11-15 20:53:40.222304	126	EXECUTED	9:2f684b29d414cd47efe3a3599f390741	dropIndex indexName=IDX_CLIENT_ATT_BY_NAME_VALUE, tableName=CLIENT_ATTRIBUTES; createIndex indexName=IDX_CLIENT_ATT_BY_NAME_VALUE, tableName=CLIENT_ATTRIBUTES		\N	4.33.0	\N	\N	3250785888
24.0.2-27228	keycloak	META-INF/jpa-changelog-24.0.2.xml	2025-11-15 20:53:40.231364	127	EXECUTED	9:eaee11f6b8aa25d2cc6a84fb86fc6238	customChange		\N	4.33.0	\N	\N	3250785888
24.0.2-27967-drop-index-if-present	keycloak	META-INF/jpa-changelog-24.0.2.xml	2025-11-15 20:53:40.236214	128	MARK_RAN	9:04baaf56c116ed19951cbc2cca584022	dropIndex indexName=IDX_CLIENT_ATT_BY_NAME_VALUE, tableName=CLIENT_ATTRIBUTES		\N	4.33.0	\N	\N	3250785888
24.0.2-27967-reindex	keycloak	META-INF/jpa-changelog-24.0.2.xml	2025-11-15 20:53:40.241824	129	MARK_RAN	9:d3d977031d431db16e2c181ce49d73e9	createIndex indexName=IDX_CLIENT_ATT_BY_NAME_VALUE, tableName=CLIENT_ATTRIBUTES		\N	4.33.0	\N	\N	3250785888
25.0.0-28265-tables	keycloak	META-INF/jpa-changelog-25.0.0.xml	2025-11-15 20:53:40.253672	130	EXECUTED	9:deda2df035df23388af95bbd36c17cef	addColumn tableName=OFFLINE_USER_SESSION; addColumn tableName=OFFLINE_CLIENT_SESSION		\N	4.33.0	\N	\N	3250785888
25.0.0-28265-index-creation	keycloak	META-INF/jpa-changelog-25.0.0.xml	2025-11-15 20:53:40.31563	131	EXECUTED	9:3e96709818458ae49f3c679ae58d263a	createIndex indexName=IDX_OFFLINE_USS_BY_LAST_SESSION_REFRESH, tableName=OFFLINE_USER_SESSION		\N	4.33.0	\N	\N	3250785888
25.0.0-28265-index-cleanup-uss-createdon	keycloak	META-INF/jpa-changelog-25.0.0.xml	2025-11-15 20:53:40.332524	132	EXECUTED	9:78ab4fc129ed5e8265dbcc3485fba92f	dropIndex indexName=IDX_OFFLINE_USS_CREATEDON, tableName=OFFLINE_USER_SESSION		\N	4.33.0	\N	\N	3250785888
25.0.0-28265-index-cleanup-uss-preload	keycloak	META-INF/jpa-changelog-25.0.0.xml	2025-11-15 20:53:40.349573	133	EXECUTED	9:de5f7c1f7e10994ed8b62e621d20eaab	dropIndex indexName=IDX_OFFLINE_USS_PRELOAD, tableName=OFFLINE_USER_SESSION		\N	4.33.0	\N	\N	3250785888
25.0.0-28265-index-cleanup-uss-by-usersess	keycloak	META-INF/jpa-changelog-25.0.0.xml	2025-11-15 20:53:40.3663	134	EXECUTED	9:6eee220d024e38e89c799417ec33667f	dropIndex indexName=IDX_OFFLINE_USS_BY_USERSESS, tableName=OFFLINE_USER_SESSION		\N	4.33.0	\N	\N	3250785888
25.0.0-28265-index-cleanup-css-preload	keycloak	META-INF/jpa-changelog-25.0.0.xml	2025-11-15 20:53:40.383532	135	EXECUTED	9:5411d2fb2891d3e8d63ddb55dfa3c0c9	dropIndex indexName=IDX_OFFLINE_CSS_PRELOAD, tableName=OFFLINE_CLIENT_SESSION		\N	4.33.0	\N	\N	3250785888
25.0.0-28265-index-2-mysql	keycloak	META-INF/jpa-changelog-25.0.0.xml	2025-11-15 20:53:40.388568	136	MARK_RAN	9:b7ef76036d3126bb83c2423bf4d449d6	createIndex indexName=IDX_OFFLINE_USS_BY_BROKER_SESSION_ID, tableName=OFFLINE_USER_SESSION		\N	4.33.0	\N	\N	3250785888
25.0.0-28265-index-2-not-mysql	keycloak	META-INF/jpa-changelog-25.0.0.xml	2025-11-15 20:53:40.460319	137	EXECUTED	9:23396cf51ab8bc1ae6f0cac7f9f6fcf7	createIndex indexName=IDX_OFFLINE_USS_BY_BROKER_SESSION_ID, tableName=OFFLINE_USER_SESSION		\N	4.33.0	\N	\N	3250785888
25.0.0-org	keycloak	META-INF/jpa-changelog-25.0.0.xml	2025-11-15 20:53:40.523133	138	EXECUTED	9:5c859965c2c9b9c72136c360649af157	createTable tableName=ORG; addUniqueConstraint constraintName=UK_ORG_NAME, tableName=ORG; addUniqueConstraint constraintName=UK_ORG_GROUP, tableName=ORG; createTable tableName=ORG_DOMAIN		\N	4.33.0	\N	\N	3250785888
unique-consentuser	keycloak	META-INF/jpa-changelog-25.0.0.xml	2025-11-15 20:53:40.549762	139	EXECUTED	9:5857626a2ea8767e9a6c66bf3a2cb32f	customChange; dropUniqueConstraint constraintName=UK_JKUWUVD56ONTGSUHOGM8UEWRT, tableName=USER_CONSENT; addUniqueConstraint constraintName=UK_LOCAL_CONSENT, tableName=USER_CONSENT; addUniqueConstraint constraintName=UK_EXTERNAL_CONSENT, tableName=...		\N	4.33.0	\N	\N	3250785888
unique-consentuser-edb-migration	keycloak	META-INF/jpa-changelog-25.0.0.xml	2025-11-15 20:53:40.566926	140	MARK_RAN	9:5857626a2ea8767e9a6c66bf3a2cb32f	customChange; dropUniqueConstraint constraintName=UK_JKUWUVD56ONTGSUHOGM8UEWRT, tableName=USER_CONSENT; addUniqueConstraint constraintName=UK_LOCAL_CONSENT, tableName=USER_CONSENT; addUniqueConstraint constraintName=UK_EXTERNAL_CONSENT, tableName=...		\N	4.33.0	\N	\N	3250785888
unique-consentuser-mysql	keycloak	META-INF/jpa-changelog-25.0.0.xml	2025-11-15 20:53:40.573921	141	MARK_RAN	9:b79478aad5adaa1bc428e31563f55e8e	customChange; dropUniqueConstraint constraintName=UK_JKUWUVD56ONTGSUHOGM8UEWRT, tableName=USER_CONSENT; addUniqueConstraint constraintName=UK_LOCAL_CONSENT, tableName=USER_CONSENT; addUniqueConstraint constraintName=UK_EXTERNAL_CONSENT, tableName=...		\N	4.33.0	\N	\N	3250785888
25.0.0-28861-index-creation	keycloak	META-INF/jpa-changelog-25.0.0.xml	2025-11-15 20:53:40.695478	142	EXECUTED	9:b9acb58ac958d9ada0fe12a5d4794ab1	createIndex indexName=IDX_PERM_TICKET_REQUESTER, tableName=RESOURCE_SERVER_PERM_TICKET; createIndex indexName=IDX_PERM_TICKET_OWNER, tableName=RESOURCE_SERVER_PERM_TICKET		\N	4.33.0	\N	\N	3250785888
26.0.0-org-alias	keycloak	META-INF/jpa-changelog-26.0.0.xml	2025-11-15 20:53:40.7155	143	EXECUTED	9:6ef7d63e4412b3c2d66ed179159886a4	addColumn tableName=ORG; update tableName=ORG; addNotNullConstraint columnName=ALIAS, tableName=ORG; addUniqueConstraint constraintName=UK_ORG_ALIAS, tableName=ORG		\N	4.33.0	\N	\N	3250785888
26.0.0-org-group	keycloak	META-INF/jpa-changelog-26.0.0.xml	2025-11-15 20:53:40.731599	144	EXECUTED	9:da8e8087d80ef2ace4f89d8c5b9ca223	addColumn tableName=KEYCLOAK_GROUP; update tableName=KEYCLOAK_GROUP; addNotNullConstraint columnName=TYPE, tableName=KEYCLOAK_GROUP; customChange		\N	4.33.0	\N	\N	3250785888
26.0.0-org-indexes	keycloak	META-INF/jpa-changelog-26.0.0.xml	2025-11-15 20:53:40.785263	145	EXECUTED	9:79b05dcd610a8c7f25ec05135eec0857	createIndex indexName=IDX_ORG_DOMAIN_ORG_ID, tableName=ORG_DOMAIN		\N	4.33.0	\N	\N	3250785888
26.0.0-org-group-membership	keycloak	META-INF/jpa-changelog-26.0.0.xml	2025-11-15 20:53:40.796111	146	EXECUTED	9:a6ace2ce583a421d89b01ba2a28dc2d4	addColumn tableName=USER_GROUP_MEMBERSHIP; update tableName=USER_GROUP_MEMBERSHIP; addNotNullConstraint columnName=MEMBERSHIP_TYPE, tableName=USER_GROUP_MEMBERSHIP		\N	4.33.0	\N	\N	3250785888
31296-persist-revoked-access-tokens	keycloak	META-INF/jpa-changelog-26.0.0.xml	2025-11-15 20:53:40.812329	147	EXECUTED	9:64ef94489d42a358e8304b0e245f0ed4	createTable tableName=REVOKED_TOKEN; addPrimaryKey constraintName=CONSTRAINT_RT, tableName=REVOKED_TOKEN		\N	4.33.0	\N	\N	3250785888
31725-index-persist-revoked-access-tokens	keycloak	META-INF/jpa-changelog-26.0.0.xml	2025-11-15 20:53:40.866194	148	EXECUTED	9:b994246ec2bf7c94da881e1d28782c7b	createIndex indexName=IDX_REV_TOKEN_ON_EXPIRE, tableName=REVOKED_TOKEN		\N	4.33.0	\N	\N	3250785888
26.0.0-idps-for-login	keycloak	META-INF/jpa-changelog-26.0.0.xml	2025-11-15 20:53:40.991184	149	EXECUTED	9:51f5fffadf986983d4bd59582c6c1604	addColumn tableName=IDENTITY_PROVIDER; createIndex indexName=IDX_IDP_REALM_ORG, tableName=IDENTITY_PROVIDER; createIndex indexName=IDX_IDP_FOR_LOGIN, tableName=IDENTITY_PROVIDER; customChange		\N	4.33.0	\N	\N	3250785888
26.0.0-32583-drop-redundant-index-on-client-session	keycloak	META-INF/jpa-changelog-26.0.0.xml	2025-11-15 20:53:41.008158	150	EXECUTED	9:24972d83bf27317a055d234187bb4af9	dropIndex indexName=IDX_US_SESS_ID_ON_CL_SESS, tableName=OFFLINE_CLIENT_SESSION		\N	4.33.0	\N	\N	3250785888
26.0.0.32582-remove-tables-user-session-user-session-note-and-client-session	keycloak	META-INF/jpa-changelog-26.0.0.xml	2025-11-15 20:53:41.031855	151	EXECUTED	9:febdc0f47f2ed241c59e60f58c3ceea5	dropTable tableName=CLIENT_SESSION_ROLE; dropTable tableName=CLIENT_SESSION_NOTE; dropTable tableName=CLIENT_SESSION_PROT_MAPPER; dropTable tableName=CLIENT_SESSION_AUTH_STATUS; dropTable tableName=CLIENT_USER_SESSION_NOTE; dropTable tableName=CLI...		\N	4.33.0	\N	\N	3250785888
26.0.0-33201-org-redirect-url	keycloak	META-INF/jpa-changelog-26.0.0.xml	2025-11-15 20:53:41.041223	152	EXECUTED	9:4d0e22b0ac68ebe9794fa9cb752ea660	addColumn tableName=ORG		\N	4.33.0	\N	\N	3250785888
29399-jdbc-ping-default	keycloak	META-INF/jpa-changelog-26.1.0.xml	2025-11-15 20:53:41.066903	153	EXECUTED	9:007dbe99d7203fca403b89d4edfdf21e	createTable tableName=JGROUPS_PING; addPrimaryKey constraintName=CONSTRAINT_JGROUPS_PING, tableName=JGROUPS_PING		\N	4.33.0	\N	\N	3250785888
26.1.0-34013	keycloak	META-INF/jpa-changelog-26.1.0.xml	2025-11-15 20:53:41.080305	154	EXECUTED	9:e6b686a15759aef99a6d758a5c4c6a26	addColumn tableName=ADMIN_EVENT_ENTITY		\N	4.33.0	\N	\N	3250785888
26.1.0-34380	keycloak	META-INF/jpa-changelog-26.1.0.xml	2025-11-15 20:53:41.090969	155	EXECUTED	9:ac8b9edb7c2b6c17a1c7a11fcf5ccf01	dropTable tableName=USERNAME_LOGIN_FAILURE		\N	4.33.0	\N	\N	3250785888
26.2.0-36750	keycloak	META-INF/jpa-changelog-26.2.0.xml	2025-11-15 20:53:41.114905	156	EXECUTED	9:b49ce951c22f7eb16480ff085640a33a	createTable tableName=SERVER_CONFIG		\N	4.33.0	\N	\N	3250785888
26.2.0-26106	keycloak	META-INF/jpa-changelog-26.2.0.xml	2025-11-15 20:53:41.12497	157	EXECUTED	9:b5877d5dab7d10ff3a9d209d7beb6680	addColumn tableName=CREDENTIAL		\N	4.33.0	\N	\N	3250785888
26.2.6-39866-duplicate	keycloak	META-INF/jpa-changelog-26.2.6.xml	2025-11-15 20:53:41.132724	158	EXECUTED	9:1dc67ccee24f30331db2cba4f372e40e	customChange		\N	4.33.0	\N	\N	3250785888
26.2.6-39866-uk	keycloak	META-INF/jpa-changelog-26.2.6.xml	2025-11-15 20:53:41.148333	159	EXECUTED	9:b70b76f47210cf0a5f4ef0e219eac7cd	addUniqueConstraint constraintName=UK_MIGRATION_VERSION, tableName=MIGRATION_MODEL		\N	4.33.0	\N	\N	3250785888
26.2.6-40088-duplicate	keycloak	META-INF/jpa-changelog-26.2.6.xml	2025-11-15 20:53:41.158808	160	EXECUTED	9:cc7e02ed69ab31979afb1982f9670e8f	customChange		\N	4.33.0	\N	\N	3250785888
26.2.6-40088-uk	keycloak	META-INF/jpa-changelog-26.2.6.xml	2025-11-15 20:53:41.174365	161	EXECUTED	9:5bb848128da7bc4595cc507383325241	addUniqueConstraint constraintName=UK_MIGRATION_UPDATE_TIME, tableName=MIGRATION_MODEL		\N	4.33.0	\N	\N	3250785888
26.3.0-groups-description	keycloak	META-INF/jpa-changelog-26.3.0.xml	2025-11-15 20:53:41.189025	162	EXECUTED	9:e1a3c05574326fb5b246b73b9a4c4d49	addColumn tableName=KEYCLOAK_GROUP		\N	4.33.0	\N	\N	3250785888
26.4.0-40933-saml-encryption-attributes	keycloak	META-INF/jpa-changelog-26.4.0.xml	2025-11-15 20:53:41.197354	163	EXECUTED	9:7e9eaba362ca105efdda202303a4fe49	customChange		\N	4.33.0	\N	\N	3250785888
26.4.0-51321	keycloak	META-INF/jpa-changelog-26.4.0.xml	2025-11-15 20:53:41.248673	164	EXECUTED	9:34bab2bc56f75ffd7e347c580874e306	createIndex indexName=IDX_EVENT_ENTITY_USER_ID_TYPE, tableName=EVENT_ENTITY		\N	4.33.0	\N	\N	3250785888
40343-workflow-state-table	keycloak	META-INF/jpa-changelog-26.4.0.xml	2025-11-15 20:53:41.36322	165	EXECUTED	9:ed3ab4723ceed210e5b5e60ac4562106	createTable tableName=WORKFLOW_STATE; addPrimaryKey constraintName=PK_WORKFLOW_STATE, tableName=WORKFLOW_STATE; addUniqueConstraint constraintName=UQ_WORKFLOW_RESOURCE, tableName=WORKFLOW_STATE; createIndex indexName=IDX_WORKFLOW_STATE_STEP, table...		\N	4.33.0	\N	\N	3250785888
26.5.0-index-offline-css-by-client	keycloak	META-INF/jpa-changelog-26.5.0.xml	2025-11-15 20:53:41.439947	166	EXECUTED	9:383e981ce95d16e32af757b7998820f7	createIndex indexName=IDX_OFFLINE_CSS_BY_CLIENT, tableName=OFFLINE_CLIENT_SESSION		\N	4.33.0	\N	\N	3250785888
26.5.0-index-offline-css-by-client-storage-provider	keycloak	META-INF/jpa-changelog-26.5.0.xml	2025-11-15 20:53:41.527101	167	EXECUTED	9:f5bc200e6fa7d7e483854dee535ca425	createIndex indexName=IDX_OFFLINE_CSS_BY_CLIENT_STORAGE_PROVIDER, tableName=OFFLINE_CLIENT_SESSION		\N	4.33.0	\N	\N	3250785888
\.


--
-- Data for Name: databasechangeloglock; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.databasechangeloglock (id, locked, lockgranted, lockedby) FROM stdin;
1	f	\N	\N
1000	f	\N	\N
\.


--
-- Data for Name: default_client_scope; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.default_client_scope (realm_id, scope_id, default_scope) FROM stdin;
4d0f72ca-22f7-4629-8072-19b75e031b32	38e0337c-7fbd-42d5-9429-f0c812309683	f
4d0f72ca-22f7-4629-8072-19b75e031b32	ba5dbb6e-da30-4eb2-910b-023a3157183f	t
4d0f72ca-22f7-4629-8072-19b75e031b32	baedf875-0425-42d0-a6c4-09c09f2cbe67	t
4d0f72ca-22f7-4629-8072-19b75e031b32	3320d469-466a-492f-8a0c-c0ecda16e99d	t
4d0f72ca-22f7-4629-8072-19b75e031b32	a20c2762-8a2c-40bd-b3bc-dd698b08b502	t
4d0f72ca-22f7-4629-8072-19b75e031b32	c3b840a0-356b-48cc-a0dc-fc230f7b88f7	f
4d0f72ca-22f7-4629-8072-19b75e031b32	d9a7b902-b808-4392-b8ee-02d808c29131	f
4d0f72ca-22f7-4629-8072-19b75e031b32	f62e00f6-92f6-4f5c-b96c-0f5e6b49cb40	t
4d0f72ca-22f7-4629-8072-19b75e031b32	155f0dc3-d7be-46fe-a617-37e9b5f131f5	t
4d0f72ca-22f7-4629-8072-19b75e031b32	e8a5e75d-d1f9-442c-a730-d724c045a960	f
4d0f72ca-22f7-4629-8072-19b75e031b32	8f41459e-67f3-4923-af3f-794cf4f1a3ae	t
4d0f72ca-22f7-4629-8072-19b75e031b32	70f5cc5e-8eb6-4634-b9a7-6e2c95e69910	t
4d0f72ca-22f7-4629-8072-19b75e031b32	46db9fb7-d546-4a87-8da6-a9ebddca826f	f
f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	1bf24b28-f28f-4f75-be4e-253041d7b032	f
f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	b0b513b4-a7cf-4202-9dd3-7c3b29e4d863	t
f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	1634f64a-15ff-4411-88d5-78c391434636	t
f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	e83c6417-8bb0-4e92-aff1-609e2023be96	t
f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	aa17a4a5-99eb-445d-92bf-d3506a1f3803	t
f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	33245472-eafd-4629-ade0-782a8359552a	f
f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	41ac740e-e42d-4b67-8307-0eee77f19d2a	f
f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	b7c90fb7-8ce5-444d-9d0b-20cfad4f55e2	t
f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	a21b9e20-0fab-46e8-b2ff-2b3006dced97	t
f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	8d4207f9-6418-4742-b7c8-49a4a5f02be0	f
f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	e1233098-3105-4b2e-a321-357996d4d01d	t
f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	c5fbedfe-1036-49b9-9017-090204e4b37e	t
f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	4f233f94-1cb8-4c86-8333-3fbc412ddf19	f
\.


--
-- Data for Name: event_entity; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.event_entity (id, client_id, details_json, error, ip_address, realm_id, session_id, event_time, type, user_id, details_json_long_value) FROM stdin;
\.


--
-- Data for Name: fed_user_attribute; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.fed_user_attribute (id, name, user_id, realm_id, storage_provider_id, value, long_value_hash, long_value_hash_lower_case, long_value) FROM stdin;
\.


--
-- Data for Name: fed_user_consent; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.fed_user_consent (id, client_id, user_id, realm_id, storage_provider_id, created_date, last_updated_date, client_storage_provider, external_client_id) FROM stdin;
\.


--
-- Data for Name: fed_user_consent_cl_scope; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.fed_user_consent_cl_scope (user_consent_id, scope_id) FROM stdin;
\.


--
-- Data for Name: fed_user_credential; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.fed_user_credential (id, salt, type, created_date, user_id, realm_id, storage_provider_id, user_label, secret_data, credential_data, priority) FROM stdin;
\.


--
-- Data for Name: fed_user_group_membership; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.fed_user_group_membership (group_id, user_id, realm_id, storage_provider_id) FROM stdin;
\.


--
-- Data for Name: fed_user_required_action; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.fed_user_required_action (required_action, user_id, realm_id, storage_provider_id) FROM stdin;
\.


--
-- Data for Name: fed_user_role_mapping; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.fed_user_role_mapping (role_id, user_id, realm_id, storage_provider_id) FROM stdin;
\.


--
-- Data for Name: federated_identity; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.federated_identity (identity_provider, realm_id, federated_user_id, federated_username, token, user_id) FROM stdin;
\.


--
-- Data for Name: federated_user; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.federated_user (id, storage_provider_id, realm_id) FROM stdin;
\.


--
-- Data for Name: group_attribute; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.group_attribute (id, name, value, group_id) FROM stdin;
\.


--
-- Data for Name: group_role_mapping; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.group_role_mapping (role_id, group_id) FROM stdin;
\.


--
-- Data for Name: identity_provider; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.identity_provider (internal_id, enabled, provider_alias, provider_id, store_token, authenticate_by_default, realm_id, add_token_role, trust_email, first_broker_login_flow_id, post_broker_login_flow_id, provider_display_name, link_only, organization_id, hide_on_login) FROM stdin;
\.


--
-- Data for Name: identity_provider_config; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.identity_provider_config (identity_provider_id, value, name) FROM stdin;
\.


--
-- Data for Name: identity_provider_mapper; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.identity_provider_mapper (id, name, idp_alias, idp_mapper_name, realm_id) FROM stdin;
\.


--
-- Data for Name: idp_mapper_config; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.idp_mapper_config (idp_mapper_id, value, name) FROM stdin;
\.


--
-- Data for Name: jgroups_ping; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.jgroups_ping (address, name, cluster_name, ip, coord) FROM stdin;
uuid://00000000-0000-0000-0000-000000000004	53a40b452853-40533	ISPN	172.18.2.6:7800	t
\.


--
-- Data for Name: keycloak_group; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.keycloak_group (id, name, parent_group, realm_id, type, description) FROM stdin;
\.


--
-- Data for Name: keycloak_role; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.keycloak_role (id, client_realm_constraint, client_role, description, name, realm_id, client, realm) FROM stdin;
0b483fe7-0d0b-49de-921c-d78c14f19eef	4d0f72ca-22f7-4629-8072-19b75e031b32	f	${role_default-roles}	default-roles-master	4d0f72ca-22f7-4629-8072-19b75e031b32	\N	\N
8165480b-2bde-4d33-b943-f85a20669068	4d0f72ca-22f7-4629-8072-19b75e031b32	f	${role_admin}	admin	4d0f72ca-22f7-4629-8072-19b75e031b32	\N	\N
a8498808-9b6c-4476-99d0-0269c65db001	4d0f72ca-22f7-4629-8072-19b75e031b32	f	${role_create-realm}	create-realm	4d0f72ca-22f7-4629-8072-19b75e031b32	\N	\N
645e748c-1c8e-4d5a-bf1b-52565b98434d	baf52920-6502-4bac-8a7f-07f0eca01bfb	t	${role_create-client}	create-client	4d0f72ca-22f7-4629-8072-19b75e031b32	baf52920-6502-4bac-8a7f-07f0eca01bfb	\N
43838a06-5a88-4aeb-a620-a51c587a945c	baf52920-6502-4bac-8a7f-07f0eca01bfb	t	${role_view-realm}	view-realm	4d0f72ca-22f7-4629-8072-19b75e031b32	baf52920-6502-4bac-8a7f-07f0eca01bfb	\N
2ac4a7ba-2be6-4248-9e5f-9f8a8b8d7e56	baf52920-6502-4bac-8a7f-07f0eca01bfb	t	${role_view-users}	view-users	4d0f72ca-22f7-4629-8072-19b75e031b32	baf52920-6502-4bac-8a7f-07f0eca01bfb	\N
33c98d15-1e33-4854-ac9f-c3cb013f66bd	baf52920-6502-4bac-8a7f-07f0eca01bfb	t	${role_view-clients}	view-clients	4d0f72ca-22f7-4629-8072-19b75e031b32	baf52920-6502-4bac-8a7f-07f0eca01bfb	\N
080dc80f-e381-41ec-8826-f0f087f3eb36	baf52920-6502-4bac-8a7f-07f0eca01bfb	t	${role_view-events}	view-events	4d0f72ca-22f7-4629-8072-19b75e031b32	baf52920-6502-4bac-8a7f-07f0eca01bfb	\N
ef6ee3ea-9f75-45ea-853b-002b5933bf5e	baf52920-6502-4bac-8a7f-07f0eca01bfb	t	${role_view-identity-providers}	view-identity-providers	4d0f72ca-22f7-4629-8072-19b75e031b32	baf52920-6502-4bac-8a7f-07f0eca01bfb	\N
07a88a9c-2b63-4241-b526-5ca17fc978c2	baf52920-6502-4bac-8a7f-07f0eca01bfb	t	${role_view-authorization}	view-authorization	4d0f72ca-22f7-4629-8072-19b75e031b32	baf52920-6502-4bac-8a7f-07f0eca01bfb	\N
a6a373df-5d44-4d93-8f37-d68b066a5a06	baf52920-6502-4bac-8a7f-07f0eca01bfb	t	${role_manage-realm}	manage-realm	4d0f72ca-22f7-4629-8072-19b75e031b32	baf52920-6502-4bac-8a7f-07f0eca01bfb	\N
4bfb9ff5-e051-412d-ba71-2396db1954a5	baf52920-6502-4bac-8a7f-07f0eca01bfb	t	${role_manage-users}	manage-users	4d0f72ca-22f7-4629-8072-19b75e031b32	baf52920-6502-4bac-8a7f-07f0eca01bfb	\N
fd9b3d70-519e-445c-a750-939f347bc83a	baf52920-6502-4bac-8a7f-07f0eca01bfb	t	${role_manage-clients}	manage-clients	4d0f72ca-22f7-4629-8072-19b75e031b32	baf52920-6502-4bac-8a7f-07f0eca01bfb	\N
b7aa5d33-2c89-4a97-bf86-85fb0e440061	baf52920-6502-4bac-8a7f-07f0eca01bfb	t	${role_manage-events}	manage-events	4d0f72ca-22f7-4629-8072-19b75e031b32	baf52920-6502-4bac-8a7f-07f0eca01bfb	\N
1ec28277-72cb-4095-a1d1-092c35ca8218	baf52920-6502-4bac-8a7f-07f0eca01bfb	t	${role_manage-identity-providers}	manage-identity-providers	4d0f72ca-22f7-4629-8072-19b75e031b32	baf52920-6502-4bac-8a7f-07f0eca01bfb	\N
8caed97b-4f66-45b1-99de-fd14bb71bc6d	baf52920-6502-4bac-8a7f-07f0eca01bfb	t	${role_manage-authorization}	manage-authorization	4d0f72ca-22f7-4629-8072-19b75e031b32	baf52920-6502-4bac-8a7f-07f0eca01bfb	\N
420b874f-9ddb-4fe3-a1e5-d7adf2e8f1a5	baf52920-6502-4bac-8a7f-07f0eca01bfb	t	${role_query-users}	query-users	4d0f72ca-22f7-4629-8072-19b75e031b32	baf52920-6502-4bac-8a7f-07f0eca01bfb	\N
90ac80a3-8f4a-4942-90c9-e7bcb29b3b57	baf52920-6502-4bac-8a7f-07f0eca01bfb	t	${role_query-clients}	query-clients	4d0f72ca-22f7-4629-8072-19b75e031b32	baf52920-6502-4bac-8a7f-07f0eca01bfb	\N
c4b4e2e1-fec0-4d2a-81d2-3a147af7178a	baf52920-6502-4bac-8a7f-07f0eca01bfb	t	${role_query-realms}	query-realms	4d0f72ca-22f7-4629-8072-19b75e031b32	baf52920-6502-4bac-8a7f-07f0eca01bfb	\N
672afcde-8884-4361-9944-d3aa763b9c15	baf52920-6502-4bac-8a7f-07f0eca01bfb	t	${role_query-groups}	query-groups	4d0f72ca-22f7-4629-8072-19b75e031b32	baf52920-6502-4bac-8a7f-07f0eca01bfb	\N
375f206b-0ce7-4224-923f-5d5e82cea331	46844015-afaa-4a34-b167-372e97c64854	t	${role_view-profile}	view-profile	4d0f72ca-22f7-4629-8072-19b75e031b32	46844015-afaa-4a34-b167-372e97c64854	\N
a62d6065-19b6-4365-b055-d27bc750f46d	46844015-afaa-4a34-b167-372e97c64854	t	${role_manage-account}	manage-account	4d0f72ca-22f7-4629-8072-19b75e031b32	46844015-afaa-4a34-b167-372e97c64854	\N
9e150400-d0ff-4d59-91ea-106c7dfa8b2a	46844015-afaa-4a34-b167-372e97c64854	t	${role_manage-account-links}	manage-account-links	4d0f72ca-22f7-4629-8072-19b75e031b32	46844015-afaa-4a34-b167-372e97c64854	\N
6a8cd9b2-d83c-4326-b5e1-74fb1bece82e	46844015-afaa-4a34-b167-372e97c64854	t	${role_view-applications}	view-applications	4d0f72ca-22f7-4629-8072-19b75e031b32	46844015-afaa-4a34-b167-372e97c64854	\N
6d2a0a1f-ea08-4ca8-8082-03a63d71d96f	46844015-afaa-4a34-b167-372e97c64854	t	${role_view-consent}	view-consent	4d0f72ca-22f7-4629-8072-19b75e031b32	46844015-afaa-4a34-b167-372e97c64854	\N
f35d3bc2-d5af-4f59-8495-b31c2115c67b	46844015-afaa-4a34-b167-372e97c64854	t	${role_manage-consent}	manage-consent	4d0f72ca-22f7-4629-8072-19b75e031b32	46844015-afaa-4a34-b167-372e97c64854	\N
678e27f6-043b-47f9-b1c4-d04b5f04380e	46844015-afaa-4a34-b167-372e97c64854	t	${role_view-groups}	view-groups	4d0f72ca-22f7-4629-8072-19b75e031b32	46844015-afaa-4a34-b167-372e97c64854	\N
25289eff-ea63-4b4e-879e-268df5ebaf15	46844015-afaa-4a34-b167-372e97c64854	t	${role_delete-account}	delete-account	4d0f72ca-22f7-4629-8072-19b75e031b32	46844015-afaa-4a34-b167-372e97c64854	\N
5891f5f6-d4ee-42a0-a057-28acbc159c22	7f629080-1afa-4c68-a96f-95b425985b11	t	${role_read-token}	read-token	4d0f72ca-22f7-4629-8072-19b75e031b32	7f629080-1afa-4c68-a96f-95b425985b11	\N
ce2dfbd1-91a0-411f-a8f9-7824ad0ad851	baf52920-6502-4bac-8a7f-07f0eca01bfb	t	${role_impersonation}	impersonation	4d0f72ca-22f7-4629-8072-19b75e031b32	baf52920-6502-4bac-8a7f-07f0eca01bfb	\N
3ce0c332-ff41-43b1-8d35-1470cb1dad43	4d0f72ca-22f7-4629-8072-19b75e031b32	f	${role_offline-access}	offline_access	4d0f72ca-22f7-4629-8072-19b75e031b32	\N	\N
6b4f3ee3-3752-41aa-af68-01ba69a794d8	4d0f72ca-22f7-4629-8072-19b75e031b32	f	${role_uma_authorization}	uma_authorization	4d0f72ca-22f7-4629-8072-19b75e031b32	\N	\N
2bc2ae90-0c09-4b47-8019-605789ea3a78	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	f	${role_default-roles}	default-roles-metamapa	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	\N	\N
37f3db72-fe19-4706-959c-5297053c9176	3bacaa5d-8396-4880-a518-57921bd5c427	t	${role_create-client}	create-client	4d0f72ca-22f7-4629-8072-19b75e031b32	3bacaa5d-8396-4880-a518-57921bd5c427	\N
db058219-2b86-4268-b40a-16679f942d0d	3bacaa5d-8396-4880-a518-57921bd5c427	t	${role_view-realm}	view-realm	4d0f72ca-22f7-4629-8072-19b75e031b32	3bacaa5d-8396-4880-a518-57921bd5c427	\N
11310786-f62e-4c18-8511-8b7ceb1f51c7	3bacaa5d-8396-4880-a518-57921bd5c427	t	${role_view-users}	view-users	4d0f72ca-22f7-4629-8072-19b75e031b32	3bacaa5d-8396-4880-a518-57921bd5c427	\N
88d5c6d8-9e6f-4e47-94a0-48a96a6a1e68	3bacaa5d-8396-4880-a518-57921bd5c427	t	${role_view-clients}	view-clients	4d0f72ca-22f7-4629-8072-19b75e031b32	3bacaa5d-8396-4880-a518-57921bd5c427	\N
0d3bf480-1093-4bcd-a3cf-f7e0ae5fab62	3bacaa5d-8396-4880-a518-57921bd5c427	t	${role_view-events}	view-events	4d0f72ca-22f7-4629-8072-19b75e031b32	3bacaa5d-8396-4880-a518-57921bd5c427	\N
7ae4fbc2-8e98-4bcc-9d37-abdc0ee8fb7a	3bacaa5d-8396-4880-a518-57921bd5c427	t	${role_view-identity-providers}	view-identity-providers	4d0f72ca-22f7-4629-8072-19b75e031b32	3bacaa5d-8396-4880-a518-57921bd5c427	\N
7584663c-adfe-40fe-b47c-a1b4d7b380c5	3bacaa5d-8396-4880-a518-57921bd5c427	t	${role_view-authorization}	view-authorization	4d0f72ca-22f7-4629-8072-19b75e031b32	3bacaa5d-8396-4880-a518-57921bd5c427	\N
f376d695-45de-4727-81eb-18de186bdac4	3bacaa5d-8396-4880-a518-57921bd5c427	t	${role_manage-realm}	manage-realm	4d0f72ca-22f7-4629-8072-19b75e031b32	3bacaa5d-8396-4880-a518-57921bd5c427	\N
1e880a51-5ee0-47e4-a8d1-00861c3335cb	3bacaa5d-8396-4880-a518-57921bd5c427	t	${role_manage-users}	manage-users	4d0f72ca-22f7-4629-8072-19b75e031b32	3bacaa5d-8396-4880-a518-57921bd5c427	\N
11ddecd0-4c79-4cd4-8930-28d7aef4d9ae	3bacaa5d-8396-4880-a518-57921bd5c427	t	${role_manage-clients}	manage-clients	4d0f72ca-22f7-4629-8072-19b75e031b32	3bacaa5d-8396-4880-a518-57921bd5c427	\N
a65d38af-12f5-45f7-bdb6-8f5b070081a0	3bacaa5d-8396-4880-a518-57921bd5c427	t	${role_manage-events}	manage-events	4d0f72ca-22f7-4629-8072-19b75e031b32	3bacaa5d-8396-4880-a518-57921bd5c427	\N
34f7c658-0055-48d6-be7b-92157d745ed0	3bacaa5d-8396-4880-a518-57921bd5c427	t	${role_manage-identity-providers}	manage-identity-providers	4d0f72ca-22f7-4629-8072-19b75e031b32	3bacaa5d-8396-4880-a518-57921bd5c427	\N
69d1db65-bea6-455c-a10e-647df89d54df	3bacaa5d-8396-4880-a518-57921bd5c427	t	${role_manage-authorization}	manage-authorization	4d0f72ca-22f7-4629-8072-19b75e031b32	3bacaa5d-8396-4880-a518-57921bd5c427	\N
200417c2-eb77-4fa7-a50f-0e0610fda800	3bacaa5d-8396-4880-a518-57921bd5c427	t	${role_query-users}	query-users	4d0f72ca-22f7-4629-8072-19b75e031b32	3bacaa5d-8396-4880-a518-57921bd5c427	\N
b83219e2-dba8-4cd0-8c0b-e5c20355f2eb	3bacaa5d-8396-4880-a518-57921bd5c427	t	${role_query-clients}	query-clients	4d0f72ca-22f7-4629-8072-19b75e031b32	3bacaa5d-8396-4880-a518-57921bd5c427	\N
92c6740e-efc7-4c60-b9fc-b32537a3e512	3bacaa5d-8396-4880-a518-57921bd5c427	t	${role_query-realms}	query-realms	4d0f72ca-22f7-4629-8072-19b75e031b32	3bacaa5d-8396-4880-a518-57921bd5c427	\N
0c8a20df-f607-4bc7-a332-c1d5a4395517	3bacaa5d-8396-4880-a518-57921bd5c427	t	${role_query-groups}	query-groups	4d0f72ca-22f7-4629-8072-19b75e031b32	3bacaa5d-8396-4880-a518-57921bd5c427	\N
dc83939a-e05f-42dd-a83c-3e342fed9bcf	78239338-edf4-48a1-8588-4b24755a42da	t	${role_realm-admin}	realm-admin	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	78239338-edf4-48a1-8588-4b24755a42da	\N
88c99bab-13b0-44a4-9de6-272c7567586f	78239338-edf4-48a1-8588-4b24755a42da	t	${role_create-client}	create-client	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	78239338-edf4-48a1-8588-4b24755a42da	\N
7966fd51-9885-410e-b76d-b46285de0ee9	78239338-edf4-48a1-8588-4b24755a42da	t	${role_view-realm}	view-realm	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	78239338-edf4-48a1-8588-4b24755a42da	\N
4744f07a-44eb-4561-818d-dc4858b46851	78239338-edf4-48a1-8588-4b24755a42da	t	${role_view-users}	view-users	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	78239338-edf4-48a1-8588-4b24755a42da	\N
0cb74dec-5b82-4c17-a871-5e0e51a9e2b9	78239338-edf4-48a1-8588-4b24755a42da	t	${role_view-clients}	view-clients	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	78239338-edf4-48a1-8588-4b24755a42da	\N
99fa7425-a388-410c-abfe-9d57ab3edca3	78239338-edf4-48a1-8588-4b24755a42da	t	${role_view-events}	view-events	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	78239338-edf4-48a1-8588-4b24755a42da	\N
0296affc-96b3-48e0-9089-6631d02b04af	78239338-edf4-48a1-8588-4b24755a42da	t	${role_view-identity-providers}	view-identity-providers	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	78239338-edf4-48a1-8588-4b24755a42da	\N
2b8946fc-3474-4cca-a2f0-be0922b2c813	78239338-edf4-48a1-8588-4b24755a42da	t	${role_view-authorization}	view-authorization	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	78239338-edf4-48a1-8588-4b24755a42da	\N
5ed1c01f-a3a8-4ab2-ad2e-541842b14bcd	78239338-edf4-48a1-8588-4b24755a42da	t	${role_manage-realm}	manage-realm	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	78239338-edf4-48a1-8588-4b24755a42da	\N
304c6600-5b1d-48a1-9e37-1c72cc978af6	78239338-edf4-48a1-8588-4b24755a42da	t	${role_manage-users}	manage-users	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	78239338-edf4-48a1-8588-4b24755a42da	\N
b19f38da-4053-4f78-a3ed-9dcc24a62a3a	78239338-edf4-48a1-8588-4b24755a42da	t	${role_manage-clients}	manage-clients	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	78239338-edf4-48a1-8588-4b24755a42da	\N
be690ff0-11ac-4be9-a725-2a1bae78767e	78239338-edf4-48a1-8588-4b24755a42da	t	${role_manage-events}	manage-events	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	78239338-edf4-48a1-8588-4b24755a42da	\N
b2621188-0f60-473d-afe6-d6946fd0f3c2	78239338-edf4-48a1-8588-4b24755a42da	t	${role_manage-identity-providers}	manage-identity-providers	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	78239338-edf4-48a1-8588-4b24755a42da	\N
a7469e5c-50a7-4dac-8d43-b11d281b8116	78239338-edf4-48a1-8588-4b24755a42da	t	${role_manage-authorization}	manage-authorization	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	78239338-edf4-48a1-8588-4b24755a42da	\N
fc113a9c-0b4b-4254-bdb8-022f6b18f02f	78239338-edf4-48a1-8588-4b24755a42da	t	${role_query-users}	query-users	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	78239338-edf4-48a1-8588-4b24755a42da	\N
790ef9d4-5631-4c6f-9ee4-d2ce358ac18d	78239338-edf4-48a1-8588-4b24755a42da	t	${role_query-clients}	query-clients	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	78239338-edf4-48a1-8588-4b24755a42da	\N
70d93d93-0963-4bd1-bc5c-960b4bec751b	78239338-edf4-48a1-8588-4b24755a42da	t	${role_query-realms}	query-realms	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	78239338-edf4-48a1-8588-4b24755a42da	\N
e0411699-1008-4b93-9251-639b21e86333	78239338-edf4-48a1-8588-4b24755a42da	t	${role_query-groups}	query-groups	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	78239338-edf4-48a1-8588-4b24755a42da	\N
41b3fc1e-c9fd-4723-8367-15ee540d2611	15d81b0f-9e39-4efa-922b-e92cda71445b	t	${role_view-profile}	view-profile	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	15d81b0f-9e39-4efa-922b-e92cda71445b	\N
0e08e27a-a621-4aaf-83df-775c7c90885d	15d81b0f-9e39-4efa-922b-e92cda71445b	t	${role_manage-account}	manage-account	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	15d81b0f-9e39-4efa-922b-e92cda71445b	\N
aff79dcc-a655-42d8-9416-cfe43fceb6da	15d81b0f-9e39-4efa-922b-e92cda71445b	t	${role_manage-account-links}	manage-account-links	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	15d81b0f-9e39-4efa-922b-e92cda71445b	\N
9cb1fd7a-ab7c-4ead-b91a-58202cada089	15d81b0f-9e39-4efa-922b-e92cda71445b	t	${role_view-applications}	view-applications	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	15d81b0f-9e39-4efa-922b-e92cda71445b	\N
35abed44-7c51-4a7f-86cf-fad8dd3fd546	15d81b0f-9e39-4efa-922b-e92cda71445b	t	${role_view-consent}	view-consent	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	15d81b0f-9e39-4efa-922b-e92cda71445b	\N
27ee8601-ec22-48e5-bb1b-54e48c47fb19	15d81b0f-9e39-4efa-922b-e92cda71445b	t	${role_manage-consent}	manage-consent	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	15d81b0f-9e39-4efa-922b-e92cda71445b	\N
01c14ac4-d5a9-4303-92fe-e826ec7caf33	15d81b0f-9e39-4efa-922b-e92cda71445b	t	${role_view-groups}	view-groups	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	15d81b0f-9e39-4efa-922b-e92cda71445b	\N
5dfe98d2-53cc-4ffb-8c75-bc0a1c95a911	15d81b0f-9e39-4efa-922b-e92cda71445b	t	${role_delete-account}	delete-account	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	15d81b0f-9e39-4efa-922b-e92cda71445b	\N
31464a70-a6a6-46cb-803c-399a0f2a5836	3bacaa5d-8396-4880-a518-57921bd5c427	t	${role_impersonation}	impersonation	4d0f72ca-22f7-4629-8072-19b75e031b32	3bacaa5d-8396-4880-a518-57921bd5c427	\N
cffda139-4643-44c7-a1e3-bfbc54091fd7	78239338-edf4-48a1-8588-4b24755a42da	t	${role_impersonation}	impersonation	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	78239338-edf4-48a1-8588-4b24755a42da	\N
5d0bb641-1aed-4e06-91f8-a55fa11c68ea	bd878ecf-e199-4ade-8d65-59d06336e887	t	${role_read-token}	read-token	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	bd878ecf-e199-4ade-8d65-59d06336e887	\N
91366d6d-bbcd-4a4a-b0bd-8e7ff4b1ffa6	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	f	${role_offline-access}	offline_access	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	\N	\N
25786de3-2bd4-4e39-8e93-06b80e5049db	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	f	${role_uma_authorization}	uma_authorization	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	\N	\N
\.


--
-- Data for Name: migration_model; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.migration_model (id, version, update_time) FROM stdin;
zv4io	26.4.5	1763250828
\.


--
-- Data for Name: offline_client_session; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.offline_client_session (user_session_id, client_id, offline_flag, "timestamp", data, client_storage_provider, external_client_id, version) FROM stdin;
fc32437d-8f93-dde4-fc04-d6f1c067ca62	3bc10d46-f019-4520-867f-a08bd65d35fc	0	1763259179	{"authMethod":"openid-connect","redirectUri":"https://keycloak-dev.metamapa.com/admin/master/console/#/metamapa/realm-settings/themes","notes":{"clientId":"3bc10d46-f019-4520-867f-a08bd65d35fc","iss":"https://keycloak-dev.metamapa.com/realms/master","startedAt":"1763257560","response_type":"code","level-of-authentication":"-1","code_challenge_method":"S256","nonce":"9ddb7398-8c28-4bb9-95e6-5cfcef72bb59","response_mode":"query","scope":"openid","userSessionStartedAt":"1763257560","redirect_uri":"https://keycloak-dev.metamapa.com/admin/master/console/#/metamapa/realm-settings/themes","state":"81d16d29-71f6-4b0c-9cc7-34ace4bc5d78","code_challenge":"Q9BXAVkprXWRvRfinEERiUIWUFdqnPPleVaN8i5pZp4","SSO_AUTH":"true"}}	local	local	11
\.


--
-- Data for Name: offline_user_session; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.offline_user_session (user_session_id, user_id, realm_id, created_on, offline_flag, data, last_session_refresh, broker_session_id, version) FROM stdin;
fc32437d-8f93-dde4-fc04-d6f1c067ca62	92546fa8-469f-4f87-9613-6441e211f934	4d0f72ca-22f7-4629-8072-19b75e031b32	1763257560	0	{"ipAddress":"172.18.2.1","authMethod":"openid-connect","rememberMe":false,"started":0,"notes":{"KC_DEVICE_NOTE":"eyJpcEFkZHJlc3MiOiIxNzIuMTguMi4xIiwib3MiOiJXaW5kb3dzIiwib3NWZXJzaW9uIjoiMTAiLCJicm93c2VyIjoiQ2hyb21lLzE0Mi4wLjAiLCJkZXZpY2UiOiJPdGhlciIsImxhc3RBY2Nlc3MiOjAsIm1vYmlsZSI6ZmFsc2V9","AUTH_TIME":"1763257560","authenticators-completed":"{\\"85d9846a-e062-4908-b5eb-e6950b9a5a5b\\":1763257559,\\"af51bee3-c707-4e2c-a974-d3616a4d98de\\":1763258354}"},"state":"LOGGED_IN"}	1763259179	\N	11
\.


--
-- Data for Name: org; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.org (id, enabled, realm_id, group_id, name, description, alias, redirect_url) FROM stdin;
\.


--
-- Data for Name: org_domain; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.org_domain (id, name, verified, org_id) FROM stdin;
\.


--
-- Data for Name: policy_config; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.policy_config (policy_id, name, value) FROM stdin;
\.


--
-- Data for Name: protocol_mapper; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.protocol_mapper (id, name, protocol, protocol_mapper_name, client_id, client_scope_id) FROM stdin;
0c35c31d-0f4d-4254-a78c-214a0e655a41	docker-v2-allow-all-mapper	docker-v2	docker-v2-allow-all-mapper	46844015-afaa-4a34-b167-372e97c64854	\N
c2ddd2d6-657b-403b-b6ab-019163a595e7	docker-v2-allow-all-mapper	docker-v2	docker-v2-allow-all-mapper	2fc5a99d-73dd-4037-a9b4-483abbb21025	\N
f918ea9c-ab8e-4a5e-847e-a36ae0d290b8	audience resolve	openid-connect	oidc-audience-resolve-mapper	2fc5a99d-73dd-4037-a9b4-483abbb21025	\N
4bc2c5f7-099d-4334-a864-b40ba060271d	docker-v2-allow-all-mapper	docker-v2	docker-v2-allow-all-mapper	7f629080-1afa-4c68-a96f-95b425985b11	\N
5787b96b-e04f-46e4-9f3d-c61f780199b0	docker-v2-allow-all-mapper	docker-v2	docker-v2-allow-all-mapper	3bc10d46-f019-4520-867f-a08bd65d35fc	\N
e7005198-c533-48bf-8b97-178794687c3a	locale	openid-connect	oidc-usermodel-attribute-mapper	3bc10d46-f019-4520-867f-a08bd65d35fc	\N
1f6a55b9-12fa-49a1-8b30-fb4ab42c565e	docker-v2-allow-all-mapper	docker-v2	docker-v2-allow-all-mapper	4abcccef-c886-4602-afb9-de5385d6d6f8	\N
73bee846-1914-4bd5-b987-c8f2f552a6df	role list	saml	saml-role-list-mapper	\N	ba5dbb6e-da30-4eb2-910b-023a3157183f
067c792a-4bf2-424e-8db3-673d13b66c2e	organization	saml	saml-organization-membership-mapper	\N	baedf875-0425-42d0-a6c4-09c09f2cbe67
c24831e4-1d22-48f0-a5d9-4c2b3efb6600	full name	openid-connect	oidc-full-name-mapper	\N	3320d469-466a-492f-8a0c-c0ecda16e99d
98c50c52-2dc5-4745-9ced-3c0e044a2aac	family name	openid-connect	oidc-usermodel-attribute-mapper	\N	3320d469-466a-492f-8a0c-c0ecda16e99d
d4bfe5a6-eaab-401c-8092-6931ec894781	given name	openid-connect	oidc-usermodel-attribute-mapper	\N	3320d469-466a-492f-8a0c-c0ecda16e99d
3e25be2f-ab5d-43a5-839f-9b220a8b9632	middle name	openid-connect	oidc-usermodel-attribute-mapper	\N	3320d469-466a-492f-8a0c-c0ecda16e99d
0d54f3f6-ee32-45c1-8c29-33cb86530866	nickname	openid-connect	oidc-usermodel-attribute-mapper	\N	3320d469-466a-492f-8a0c-c0ecda16e99d
53390d8c-b971-4ffd-920a-a48fd0c99d24	username	openid-connect	oidc-usermodel-attribute-mapper	\N	3320d469-466a-492f-8a0c-c0ecda16e99d
d4d234a6-2fbd-47e3-b5b4-6e43107a18e7	profile	openid-connect	oidc-usermodel-attribute-mapper	\N	3320d469-466a-492f-8a0c-c0ecda16e99d
24f4bf64-9f5c-4db8-8bb0-b0a343fbb1cf	picture	openid-connect	oidc-usermodel-attribute-mapper	\N	3320d469-466a-492f-8a0c-c0ecda16e99d
d1c28e6a-e508-4044-b107-9beb9f433978	website	openid-connect	oidc-usermodel-attribute-mapper	\N	3320d469-466a-492f-8a0c-c0ecda16e99d
6e54dcbd-2455-4af8-b79f-5366f33a35f1	gender	openid-connect	oidc-usermodel-attribute-mapper	\N	3320d469-466a-492f-8a0c-c0ecda16e99d
7d58082e-0925-466e-be00-972cafd601bd	birthdate	openid-connect	oidc-usermodel-attribute-mapper	\N	3320d469-466a-492f-8a0c-c0ecda16e99d
19fefa94-6595-4f93-ac6d-52573ca4fd0f	zoneinfo	openid-connect	oidc-usermodel-attribute-mapper	\N	3320d469-466a-492f-8a0c-c0ecda16e99d
4adc8e51-8af1-4505-b219-e56542c1064b	locale	openid-connect	oidc-usermodel-attribute-mapper	\N	3320d469-466a-492f-8a0c-c0ecda16e99d
3edd73b3-5339-4849-955d-887d707ce2bb	updated at	openid-connect	oidc-usermodel-attribute-mapper	\N	3320d469-466a-492f-8a0c-c0ecda16e99d
978d5316-d766-40a7-9702-56d23de65e6c	email	openid-connect	oidc-usermodel-attribute-mapper	\N	a20c2762-8a2c-40bd-b3bc-dd698b08b502
b4f1cf01-d5f2-4183-9663-639a04482d84	email verified	openid-connect	oidc-usermodel-property-mapper	\N	a20c2762-8a2c-40bd-b3bc-dd698b08b502
aee2528f-cd96-4a41-b88f-5839d7fb01e7	address	openid-connect	oidc-address-mapper	\N	c3b840a0-356b-48cc-a0dc-fc230f7b88f7
0456cb51-992b-4824-95a3-014162f9ef92	phone number	openid-connect	oidc-usermodel-attribute-mapper	\N	d9a7b902-b808-4392-b8ee-02d808c29131
7b32114e-5740-4413-a704-ca9e8b8a390d	phone number verified	openid-connect	oidc-usermodel-attribute-mapper	\N	d9a7b902-b808-4392-b8ee-02d808c29131
e8bdefa2-f505-44d5-8e12-82468d11995a	realm roles	openid-connect	oidc-usermodel-realm-role-mapper	\N	f62e00f6-92f6-4f5c-b96c-0f5e6b49cb40
2e90e87e-2707-4a61-8f0f-3ee26982b381	client roles	openid-connect	oidc-usermodel-client-role-mapper	\N	f62e00f6-92f6-4f5c-b96c-0f5e6b49cb40
e0ebe9f8-dc45-430c-8e4b-3ba40b69b28f	audience resolve	openid-connect	oidc-audience-resolve-mapper	\N	f62e00f6-92f6-4f5c-b96c-0f5e6b49cb40
b1b8bfd6-e9e0-4dc6-9f23-a1aa1489d96f	allowed web origins	openid-connect	oidc-allowed-origins-mapper	\N	155f0dc3-d7be-46fe-a617-37e9b5f131f5
5288c8f7-5dc4-4213-9f63-eae371d63c4e	upn	openid-connect	oidc-usermodel-attribute-mapper	\N	e8a5e75d-d1f9-442c-a730-d724c045a960
77e93961-5200-4da8-8707-eb1972ab06ba	groups	openid-connect	oidc-usermodel-realm-role-mapper	\N	e8a5e75d-d1f9-442c-a730-d724c045a960
174990b6-7015-49f7-922a-25b81325d830	acr loa level	openid-connect	oidc-acr-mapper	\N	8f41459e-67f3-4923-af3f-794cf4f1a3ae
d62425d2-37ee-4484-921c-c5b539735843	auth_time	openid-connect	oidc-usersessionmodel-note-mapper	\N	70f5cc5e-8eb6-4634-b9a7-6e2c95e69910
82138607-b7d9-40ea-a7f1-6c8f39993364	sub	openid-connect	oidc-sub-mapper	\N	70f5cc5e-8eb6-4634-b9a7-6e2c95e69910
349b7d42-5769-41eb-981c-7a1ab99770ca	Client ID	openid-connect	oidc-usersessionmodel-note-mapper	\N	7d5d0d28-4557-4f7c-ba84-94f69714fae3
1c3bff4d-a890-4f19-b1f7-b0ed8215c02d	Client Host	openid-connect	oidc-usersessionmodel-note-mapper	\N	7d5d0d28-4557-4f7c-ba84-94f69714fae3
d540d38e-52a1-40b5-92eb-29fa6bf52309	Client IP Address	openid-connect	oidc-usersessionmodel-note-mapper	\N	7d5d0d28-4557-4f7c-ba84-94f69714fae3
e17fd20b-ca71-4bde-baa3-ffcae6fa0e51	organization	openid-connect	oidc-organization-membership-mapper	\N	46db9fb7-d546-4a87-8da6-a9ebddca826f
21cddb58-b97e-483c-8078-f1d0c973004d	docker-v2-allow-all-mapper	docker-v2	docker-v2-allow-all-mapper	78239338-edf4-48a1-8588-4b24755a42da	\N
f8c09aae-6a9e-4c76-9401-74816ba7db8f	docker-v2-allow-all-mapper	docker-v2	docker-v2-allow-all-mapper	15d81b0f-9e39-4efa-922b-e92cda71445b	\N
44896351-6bb7-4303-ac69-67a01c41edf4	docker-v2-allow-all-mapper	docker-v2	docker-v2-allow-all-mapper	0b77f33f-e3a6-4af8-8ee0-bcc58aed148c	\N
91868b6d-896c-43be-8240-1703d70e4f7c	audience resolve	openid-connect	oidc-audience-resolve-mapper	0b77f33f-e3a6-4af8-8ee0-bcc58aed148c	\N
9eca1436-d882-4dfd-b8a3-67efe03ed7d8	docker-v2-allow-all-mapper	docker-v2	docker-v2-allow-all-mapper	bd878ecf-e199-4ade-8d65-59d06336e887	\N
1eaa9ba6-0fb2-42a3-a63d-57d3563fb8d1	docker-v2-allow-all-mapper	docker-v2	docker-v2-allow-all-mapper	d8c9aba6-f739-47ab-ad8d-1eade4d9c355	\N
7f1230c2-bc14-470f-a8dc-4496861474e8	docker-v2-allow-all-mapper	docker-v2	docker-v2-allow-all-mapper	41cff4cd-f0eb-43da-86ca-afd1eba63c87	\N
1acf723e-5958-44c8-8a0d-7e76b86e1229	role list	saml	saml-role-list-mapper	\N	b0b513b4-a7cf-4202-9dd3-7c3b29e4d863
f3c4fa80-73a7-4674-a12e-a0493386f6ac	organization	saml	saml-organization-membership-mapper	\N	1634f64a-15ff-4411-88d5-78c391434636
4a5aafab-e8d8-44f3-9a1a-2183adcbb59a	full name	openid-connect	oidc-full-name-mapper	\N	e83c6417-8bb0-4e92-aff1-609e2023be96
50d92ec9-2069-4b7b-857e-f75ea9867624	family name	openid-connect	oidc-usermodel-attribute-mapper	\N	e83c6417-8bb0-4e92-aff1-609e2023be96
973d24b0-657b-473e-8523-2684696567ec	given name	openid-connect	oidc-usermodel-attribute-mapper	\N	e83c6417-8bb0-4e92-aff1-609e2023be96
b6387f5b-97eb-4f05-984c-5ad0d1e5f352	middle name	openid-connect	oidc-usermodel-attribute-mapper	\N	e83c6417-8bb0-4e92-aff1-609e2023be96
bff73b72-051f-465f-8479-4f3466d91e1c	nickname	openid-connect	oidc-usermodel-attribute-mapper	\N	e83c6417-8bb0-4e92-aff1-609e2023be96
f6f3c084-eaf0-4a35-bb3a-b3119402f179	username	openid-connect	oidc-usermodel-attribute-mapper	\N	e83c6417-8bb0-4e92-aff1-609e2023be96
cb9e4bb3-0da3-4a77-82f5-aa981e22aecf	profile	openid-connect	oidc-usermodel-attribute-mapper	\N	e83c6417-8bb0-4e92-aff1-609e2023be96
f6cf2b4a-a208-4e9f-9c74-6cf994a8d54e	picture	openid-connect	oidc-usermodel-attribute-mapper	\N	e83c6417-8bb0-4e92-aff1-609e2023be96
1f572782-d715-4bfb-9bd8-0c3b0611505a	website	openid-connect	oidc-usermodel-attribute-mapper	\N	e83c6417-8bb0-4e92-aff1-609e2023be96
b4baa7b2-fa42-4563-80a5-186f8b542697	gender	openid-connect	oidc-usermodel-attribute-mapper	\N	e83c6417-8bb0-4e92-aff1-609e2023be96
ab03c783-eb15-403d-9f62-45cef7e8c105	birthdate	openid-connect	oidc-usermodel-attribute-mapper	\N	e83c6417-8bb0-4e92-aff1-609e2023be96
fa667b8f-8baa-43e0-9f63-dcd0e110e97f	zoneinfo	openid-connect	oidc-usermodel-attribute-mapper	\N	e83c6417-8bb0-4e92-aff1-609e2023be96
8d5305e7-350c-4e97-bb1b-41a74b4a8ff9	locale	openid-connect	oidc-usermodel-attribute-mapper	\N	e83c6417-8bb0-4e92-aff1-609e2023be96
3e497365-720e-46ff-893c-3d1af8405596	updated at	openid-connect	oidc-usermodel-attribute-mapper	\N	e83c6417-8bb0-4e92-aff1-609e2023be96
3ec2188c-c0c0-4d51-84b0-80c33eed7548	email	openid-connect	oidc-usermodel-attribute-mapper	\N	aa17a4a5-99eb-445d-92bf-d3506a1f3803
b2f5ab7a-e11f-48d5-9e6c-c38f21956555	email verified	openid-connect	oidc-usermodel-property-mapper	\N	aa17a4a5-99eb-445d-92bf-d3506a1f3803
b9209d19-681a-4d34-abf6-0d7b1910ee83	address	openid-connect	oidc-address-mapper	\N	33245472-eafd-4629-ade0-782a8359552a
4b740443-f282-41cb-a741-8ad46a03fb98	phone number	openid-connect	oidc-usermodel-attribute-mapper	\N	41ac740e-e42d-4b67-8307-0eee77f19d2a
d7bd5009-2f2e-4b76-b67f-e5d4c4549fec	phone number verified	openid-connect	oidc-usermodel-attribute-mapper	\N	41ac740e-e42d-4b67-8307-0eee77f19d2a
4199b55c-79e9-485f-97d7-f7830634cfaa	realm roles	openid-connect	oidc-usermodel-realm-role-mapper	\N	b7c90fb7-8ce5-444d-9d0b-20cfad4f55e2
a8d6f5b6-25e7-4e6d-bee8-d4f83e2f3ed2	client roles	openid-connect	oidc-usermodel-client-role-mapper	\N	b7c90fb7-8ce5-444d-9d0b-20cfad4f55e2
d808fa36-8a37-447c-ac2f-daf759014ef8	audience resolve	openid-connect	oidc-audience-resolve-mapper	\N	b7c90fb7-8ce5-444d-9d0b-20cfad4f55e2
f0635c55-fb6d-4cda-bf58-f1999818e0a7	allowed web origins	openid-connect	oidc-allowed-origins-mapper	\N	a21b9e20-0fab-46e8-b2ff-2b3006dced97
899fb5ca-7bb8-4264-85e8-76ecc4b7b9b9	upn	openid-connect	oidc-usermodel-attribute-mapper	\N	8d4207f9-6418-4742-b7c8-49a4a5f02be0
b5201c8b-728f-492a-94d7-9b9dc953889c	groups	openid-connect	oidc-usermodel-realm-role-mapper	\N	8d4207f9-6418-4742-b7c8-49a4a5f02be0
b94bb6a9-aaef-4e8b-9657-7c935fb95ee1	acr loa level	openid-connect	oidc-acr-mapper	\N	e1233098-3105-4b2e-a321-357996d4d01d
90f78d4d-a002-4727-91b2-e5ab6855b94b	auth_time	openid-connect	oidc-usersessionmodel-note-mapper	\N	c5fbedfe-1036-49b9-9017-090204e4b37e
c35f65dd-6c96-4d37-87cf-df4a593ea212	sub	openid-connect	oidc-sub-mapper	\N	c5fbedfe-1036-49b9-9017-090204e4b37e
a2d6c03a-4ec8-4107-a340-946c49df816d	Client ID	openid-connect	oidc-usersessionmodel-note-mapper	\N	2ea57a0c-1432-42e4-b834-908ea19fc8a2
e40bcd7b-8d94-45e7-bc3e-b511c3fad1af	Client Host	openid-connect	oidc-usersessionmodel-note-mapper	\N	2ea57a0c-1432-42e4-b834-908ea19fc8a2
a1084ac4-4f10-4784-8a97-9dae03e2731e	Client IP Address	openid-connect	oidc-usersessionmodel-note-mapper	\N	2ea57a0c-1432-42e4-b834-908ea19fc8a2
cd34b6f3-c015-4d75-aca3-d0b9d4792f24	organization	openid-connect	oidc-organization-membership-mapper	\N	4f233f94-1cb8-4c86-8333-3fbc412ddf19
e0d06ce0-3eb2-4155-90ba-5e74659614d0	locale	openid-connect	oidc-usermodel-attribute-mapper	d8c9aba6-f739-47ab-ad8d-1eade4d9c355	\N
28d29f36-1d15-4c16-8356-ae3c600030b7	docker-v2-allow-all-mapper	docker-v2	docker-v2-allow-all-mapper	5a3aacb6-d697-4661-99bd-0587d2820ca3	\N
\.


--
-- Data for Name: protocol_mapper_config; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.protocol_mapper_config (protocol_mapper_id, value, name) FROM stdin;
e7005198-c533-48bf-8b97-178794687c3a	true	introspection.token.claim
e7005198-c533-48bf-8b97-178794687c3a	true	userinfo.token.claim
e7005198-c533-48bf-8b97-178794687c3a	locale	user.attribute
e7005198-c533-48bf-8b97-178794687c3a	true	id.token.claim
e7005198-c533-48bf-8b97-178794687c3a	true	access.token.claim
e7005198-c533-48bf-8b97-178794687c3a	locale	claim.name
e7005198-c533-48bf-8b97-178794687c3a	String	jsonType.label
73bee846-1914-4bd5-b987-c8f2f552a6df	false	single
73bee846-1914-4bd5-b987-c8f2f552a6df	Basic	attribute.nameformat
73bee846-1914-4bd5-b987-c8f2f552a6df	Role	attribute.name
0d54f3f6-ee32-45c1-8c29-33cb86530866	true	introspection.token.claim
0d54f3f6-ee32-45c1-8c29-33cb86530866	true	userinfo.token.claim
0d54f3f6-ee32-45c1-8c29-33cb86530866	nickname	user.attribute
0d54f3f6-ee32-45c1-8c29-33cb86530866	true	id.token.claim
0d54f3f6-ee32-45c1-8c29-33cb86530866	true	access.token.claim
0d54f3f6-ee32-45c1-8c29-33cb86530866	nickname	claim.name
0d54f3f6-ee32-45c1-8c29-33cb86530866	String	jsonType.label
19fefa94-6595-4f93-ac6d-52573ca4fd0f	true	introspection.token.claim
19fefa94-6595-4f93-ac6d-52573ca4fd0f	true	userinfo.token.claim
19fefa94-6595-4f93-ac6d-52573ca4fd0f	zoneinfo	user.attribute
19fefa94-6595-4f93-ac6d-52573ca4fd0f	true	id.token.claim
19fefa94-6595-4f93-ac6d-52573ca4fd0f	true	access.token.claim
19fefa94-6595-4f93-ac6d-52573ca4fd0f	zoneinfo	claim.name
19fefa94-6595-4f93-ac6d-52573ca4fd0f	String	jsonType.label
24f4bf64-9f5c-4db8-8bb0-b0a343fbb1cf	true	introspection.token.claim
24f4bf64-9f5c-4db8-8bb0-b0a343fbb1cf	true	userinfo.token.claim
24f4bf64-9f5c-4db8-8bb0-b0a343fbb1cf	picture	user.attribute
24f4bf64-9f5c-4db8-8bb0-b0a343fbb1cf	true	id.token.claim
24f4bf64-9f5c-4db8-8bb0-b0a343fbb1cf	true	access.token.claim
24f4bf64-9f5c-4db8-8bb0-b0a343fbb1cf	picture	claim.name
24f4bf64-9f5c-4db8-8bb0-b0a343fbb1cf	String	jsonType.label
3e25be2f-ab5d-43a5-839f-9b220a8b9632	true	introspection.token.claim
3e25be2f-ab5d-43a5-839f-9b220a8b9632	true	userinfo.token.claim
3e25be2f-ab5d-43a5-839f-9b220a8b9632	middleName	user.attribute
3e25be2f-ab5d-43a5-839f-9b220a8b9632	true	id.token.claim
3e25be2f-ab5d-43a5-839f-9b220a8b9632	true	access.token.claim
3e25be2f-ab5d-43a5-839f-9b220a8b9632	middle_name	claim.name
3e25be2f-ab5d-43a5-839f-9b220a8b9632	String	jsonType.label
3edd73b3-5339-4849-955d-887d707ce2bb	true	introspection.token.claim
3edd73b3-5339-4849-955d-887d707ce2bb	true	userinfo.token.claim
3edd73b3-5339-4849-955d-887d707ce2bb	updatedAt	user.attribute
3edd73b3-5339-4849-955d-887d707ce2bb	true	id.token.claim
3edd73b3-5339-4849-955d-887d707ce2bb	true	access.token.claim
3edd73b3-5339-4849-955d-887d707ce2bb	updated_at	claim.name
3edd73b3-5339-4849-955d-887d707ce2bb	long	jsonType.label
4adc8e51-8af1-4505-b219-e56542c1064b	true	introspection.token.claim
4adc8e51-8af1-4505-b219-e56542c1064b	true	userinfo.token.claim
4adc8e51-8af1-4505-b219-e56542c1064b	locale	user.attribute
4adc8e51-8af1-4505-b219-e56542c1064b	true	id.token.claim
4adc8e51-8af1-4505-b219-e56542c1064b	true	access.token.claim
4adc8e51-8af1-4505-b219-e56542c1064b	locale	claim.name
4adc8e51-8af1-4505-b219-e56542c1064b	String	jsonType.label
53390d8c-b971-4ffd-920a-a48fd0c99d24	true	introspection.token.claim
53390d8c-b971-4ffd-920a-a48fd0c99d24	true	userinfo.token.claim
53390d8c-b971-4ffd-920a-a48fd0c99d24	username	user.attribute
53390d8c-b971-4ffd-920a-a48fd0c99d24	true	id.token.claim
53390d8c-b971-4ffd-920a-a48fd0c99d24	true	access.token.claim
53390d8c-b971-4ffd-920a-a48fd0c99d24	preferred_username	claim.name
53390d8c-b971-4ffd-920a-a48fd0c99d24	String	jsonType.label
6e54dcbd-2455-4af8-b79f-5366f33a35f1	true	introspection.token.claim
6e54dcbd-2455-4af8-b79f-5366f33a35f1	true	userinfo.token.claim
6e54dcbd-2455-4af8-b79f-5366f33a35f1	gender	user.attribute
6e54dcbd-2455-4af8-b79f-5366f33a35f1	true	id.token.claim
6e54dcbd-2455-4af8-b79f-5366f33a35f1	true	access.token.claim
6e54dcbd-2455-4af8-b79f-5366f33a35f1	gender	claim.name
6e54dcbd-2455-4af8-b79f-5366f33a35f1	String	jsonType.label
7d58082e-0925-466e-be00-972cafd601bd	true	introspection.token.claim
7d58082e-0925-466e-be00-972cafd601bd	true	userinfo.token.claim
7d58082e-0925-466e-be00-972cafd601bd	birthdate	user.attribute
7d58082e-0925-466e-be00-972cafd601bd	true	id.token.claim
7d58082e-0925-466e-be00-972cafd601bd	true	access.token.claim
7d58082e-0925-466e-be00-972cafd601bd	birthdate	claim.name
7d58082e-0925-466e-be00-972cafd601bd	String	jsonType.label
98c50c52-2dc5-4745-9ced-3c0e044a2aac	true	introspection.token.claim
98c50c52-2dc5-4745-9ced-3c0e044a2aac	true	userinfo.token.claim
98c50c52-2dc5-4745-9ced-3c0e044a2aac	lastName	user.attribute
98c50c52-2dc5-4745-9ced-3c0e044a2aac	true	id.token.claim
98c50c52-2dc5-4745-9ced-3c0e044a2aac	true	access.token.claim
98c50c52-2dc5-4745-9ced-3c0e044a2aac	family_name	claim.name
98c50c52-2dc5-4745-9ced-3c0e044a2aac	String	jsonType.label
c24831e4-1d22-48f0-a5d9-4c2b3efb6600	true	introspection.token.claim
c24831e4-1d22-48f0-a5d9-4c2b3efb6600	true	userinfo.token.claim
c24831e4-1d22-48f0-a5d9-4c2b3efb6600	true	id.token.claim
c24831e4-1d22-48f0-a5d9-4c2b3efb6600	true	access.token.claim
d1c28e6a-e508-4044-b107-9beb9f433978	true	introspection.token.claim
d1c28e6a-e508-4044-b107-9beb9f433978	true	userinfo.token.claim
d1c28e6a-e508-4044-b107-9beb9f433978	website	user.attribute
d1c28e6a-e508-4044-b107-9beb9f433978	true	id.token.claim
d1c28e6a-e508-4044-b107-9beb9f433978	true	access.token.claim
d1c28e6a-e508-4044-b107-9beb9f433978	website	claim.name
d1c28e6a-e508-4044-b107-9beb9f433978	String	jsonType.label
d4bfe5a6-eaab-401c-8092-6931ec894781	true	introspection.token.claim
d4bfe5a6-eaab-401c-8092-6931ec894781	true	userinfo.token.claim
d4bfe5a6-eaab-401c-8092-6931ec894781	firstName	user.attribute
d4bfe5a6-eaab-401c-8092-6931ec894781	true	id.token.claim
d4bfe5a6-eaab-401c-8092-6931ec894781	true	access.token.claim
d4bfe5a6-eaab-401c-8092-6931ec894781	given_name	claim.name
d4bfe5a6-eaab-401c-8092-6931ec894781	String	jsonType.label
d4d234a6-2fbd-47e3-b5b4-6e43107a18e7	true	introspection.token.claim
d4d234a6-2fbd-47e3-b5b4-6e43107a18e7	true	userinfo.token.claim
d4d234a6-2fbd-47e3-b5b4-6e43107a18e7	profile	user.attribute
d4d234a6-2fbd-47e3-b5b4-6e43107a18e7	true	id.token.claim
d4d234a6-2fbd-47e3-b5b4-6e43107a18e7	true	access.token.claim
d4d234a6-2fbd-47e3-b5b4-6e43107a18e7	profile	claim.name
d4d234a6-2fbd-47e3-b5b4-6e43107a18e7	String	jsonType.label
978d5316-d766-40a7-9702-56d23de65e6c	true	introspection.token.claim
978d5316-d766-40a7-9702-56d23de65e6c	true	userinfo.token.claim
978d5316-d766-40a7-9702-56d23de65e6c	email	user.attribute
978d5316-d766-40a7-9702-56d23de65e6c	true	id.token.claim
978d5316-d766-40a7-9702-56d23de65e6c	true	access.token.claim
978d5316-d766-40a7-9702-56d23de65e6c	email	claim.name
978d5316-d766-40a7-9702-56d23de65e6c	String	jsonType.label
b4f1cf01-d5f2-4183-9663-639a04482d84	true	introspection.token.claim
b4f1cf01-d5f2-4183-9663-639a04482d84	true	userinfo.token.claim
b4f1cf01-d5f2-4183-9663-639a04482d84	emailVerified	user.attribute
b4f1cf01-d5f2-4183-9663-639a04482d84	true	id.token.claim
b4f1cf01-d5f2-4183-9663-639a04482d84	true	access.token.claim
b4f1cf01-d5f2-4183-9663-639a04482d84	email_verified	claim.name
b4f1cf01-d5f2-4183-9663-639a04482d84	boolean	jsonType.label
aee2528f-cd96-4a41-b88f-5839d7fb01e7	formatted	user.attribute.formatted
aee2528f-cd96-4a41-b88f-5839d7fb01e7	country	user.attribute.country
aee2528f-cd96-4a41-b88f-5839d7fb01e7	true	introspection.token.claim
aee2528f-cd96-4a41-b88f-5839d7fb01e7	postal_code	user.attribute.postal_code
aee2528f-cd96-4a41-b88f-5839d7fb01e7	true	userinfo.token.claim
aee2528f-cd96-4a41-b88f-5839d7fb01e7	street	user.attribute.street
aee2528f-cd96-4a41-b88f-5839d7fb01e7	true	id.token.claim
aee2528f-cd96-4a41-b88f-5839d7fb01e7	region	user.attribute.region
aee2528f-cd96-4a41-b88f-5839d7fb01e7	true	access.token.claim
aee2528f-cd96-4a41-b88f-5839d7fb01e7	locality	user.attribute.locality
0456cb51-992b-4824-95a3-014162f9ef92	true	introspection.token.claim
0456cb51-992b-4824-95a3-014162f9ef92	true	userinfo.token.claim
0456cb51-992b-4824-95a3-014162f9ef92	phoneNumber	user.attribute
0456cb51-992b-4824-95a3-014162f9ef92	true	id.token.claim
0456cb51-992b-4824-95a3-014162f9ef92	true	access.token.claim
0456cb51-992b-4824-95a3-014162f9ef92	phone_number	claim.name
0456cb51-992b-4824-95a3-014162f9ef92	String	jsonType.label
7b32114e-5740-4413-a704-ca9e8b8a390d	true	introspection.token.claim
7b32114e-5740-4413-a704-ca9e8b8a390d	true	userinfo.token.claim
7b32114e-5740-4413-a704-ca9e8b8a390d	phoneNumberVerified	user.attribute
7b32114e-5740-4413-a704-ca9e8b8a390d	true	id.token.claim
7b32114e-5740-4413-a704-ca9e8b8a390d	true	access.token.claim
7b32114e-5740-4413-a704-ca9e8b8a390d	phone_number_verified	claim.name
7b32114e-5740-4413-a704-ca9e8b8a390d	boolean	jsonType.label
2e90e87e-2707-4a61-8f0f-3ee26982b381	true	introspection.token.claim
2e90e87e-2707-4a61-8f0f-3ee26982b381	true	multivalued
2e90e87e-2707-4a61-8f0f-3ee26982b381	foo	user.attribute
2e90e87e-2707-4a61-8f0f-3ee26982b381	true	access.token.claim
2e90e87e-2707-4a61-8f0f-3ee26982b381	resource_access.${client_id}.roles	claim.name
2e90e87e-2707-4a61-8f0f-3ee26982b381	String	jsonType.label
e0ebe9f8-dc45-430c-8e4b-3ba40b69b28f	true	introspection.token.claim
e0ebe9f8-dc45-430c-8e4b-3ba40b69b28f	true	access.token.claim
e8bdefa2-f505-44d5-8e12-82468d11995a	true	introspection.token.claim
e8bdefa2-f505-44d5-8e12-82468d11995a	true	multivalued
e8bdefa2-f505-44d5-8e12-82468d11995a	foo	user.attribute
e8bdefa2-f505-44d5-8e12-82468d11995a	true	access.token.claim
e8bdefa2-f505-44d5-8e12-82468d11995a	realm_access.roles	claim.name
e8bdefa2-f505-44d5-8e12-82468d11995a	String	jsonType.label
b1b8bfd6-e9e0-4dc6-9f23-a1aa1489d96f	true	introspection.token.claim
b1b8bfd6-e9e0-4dc6-9f23-a1aa1489d96f	true	access.token.claim
5288c8f7-5dc4-4213-9f63-eae371d63c4e	true	introspection.token.claim
5288c8f7-5dc4-4213-9f63-eae371d63c4e	true	userinfo.token.claim
5288c8f7-5dc4-4213-9f63-eae371d63c4e	username	user.attribute
5288c8f7-5dc4-4213-9f63-eae371d63c4e	true	id.token.claim
5288c8f7-5dc4-4213-9f63-eae371d63c4e	true	access.token.claim
5288c8f7-5dc4-4213-9f63-eae371d63c4e	upn	claim.name
5288c8f7-5dc4-4213-9f63-eae371d63c4e	String	jsonType.label
77e93961-5200-4da8-8707-eb1972ab06ba	true	introspection.token.claim
77e93961-5200-4da8-8707-eb1972ab06ba	true	multivalued
77e93961-5200-4da8-8707-eb1972ab06ba	foo	user.attribute
77e93961-5200-4da8-8707-eb1972ab06ba	true	id.token.claim
77e93961-5200-4da8-8707-eb1972ab06ba	true	access.token.claim
77e93961-5200-4da8-8707-eb1972ab06ba	groups	claim.name
77e93961-5200-4da8-8707-eb1972ab06ba	String	jsonType.label
174990b6-7015-49f7-922a-25b81325d830	true	introspection.token.claim
174990b6-7015-49f7-922a-25b81325d830	true	id.token.claim
174990b6-7015-49f7-922a-25b81325d830	true	access.token.claim
82138607-b7d9-40ea-a7f1-6c8f39993364	true	introspection.token.claim
82138607-b7d9-40ea-a7f1-6c8f39993364	true	access.token.claim
d62425d2-37ee-4484-921c-c5b539735843	AUTH_TIME	user.session.note
d62425d2-37ee-4484-921c-c5b539735843	true	introspection.token.claim
d62425d2-37ee-4484-921c-c5b539735843	true	id.token.claim
d62425d2-37ee-4484-921c-c5b539735843	true	access.token.claim
d62425d2-37ee-4484-921c-c5b539735843	auth_time	claim.name
d62425d2-37ee-4484-921c-c5b539735843	long	jsonType.label
1c3bff4d-a890-4f19-b1f7-b0ed8215c02d	clientHost	user.session.note
1c3bff4d-a890-4f19-b1f7-b0ed8215c02d	true	introspection.token.claim
1c3bff4d-a890-4f19-b1f7-b0ed8215c02d	true	id.token.claim
1c3bff4d-a890-4f19-b1f7-b0ed8215c02d	true	access.token.claim
1c3bff4d-a890-4f19-b1f7-b0ed8215c02d	clientHost	claim.name
1c3bff4d-a890-4f19-b1f7-b0ed8215c02d	String	jsonType.label
349b7d42-5769-41eb-981c-7a1ab99770ca	client_id	user.session.note
349b7d42-5769-41eb-981c-7a1ab99770ca	true	introspection.token.claim
349b7d42-5769-41eb-981c-7a1ab99770ca	true	id.token.claim
349b7d42-5769-41eb-981c-7a1ab99770ca	true	access.token.claim
349b7d42-5769-41eb-981c-7a1ab99770ca	client_id	claim.name
349b7d42-5769-41eb-981c-7a1ab99770ca	String	jsonType.label
d540d38e-52a1-40b5-92eb-29fa6bf52309	clientAddress	user.session.note
d540d38e-52a1-40b5-92eb-29fa6bf52309	true	introspection.token.claim
d540d38e-52a1-40b5-92eb-29fa6bf52309	true	id.token.claim
d540d38e-52a1-40b5-92eb-29fa6bf52309	true	access.token.claim
d540d38e-52a1-40b5-92eb-29fa6bf52309	clientAddress	claim.name
d540d38e-52a1-40b5-92eb-29fa6bf52309	String	jsonType.label
e17fd20b-ca71-4bde-baa3-ffcae6fa0e51	true	introspection.token.claim
e17fd20b-ca71-4bde-baa3-ffcae6fa0e51	true	multivalued
e17fd20b-ca71-4bde-baa3-ffcae6fa0e51	true	id.token.claim
e17fd20b-ca71-4bde-baa3-ffcae6fa0e51	true	access.token.claim
e17fd20b-ca71-4bde-baa3-ffcae6fa0e51	organization	claim.name
e17fd20b-ca71-4bde-baa3-ffcae6fa0e51	String	jsonType.label
1acf723e-5958-44c8-8a0d-7e76b86e1229	false	single
1acf723e-5958-44c8-8a0d-7e76b86e1229	Basic	attribute.nameformat
1acf723e-5958-44c8-8a0d-7e76b86e1229	Role	attribute.name
1f572782-d715-4bfb-9bd8-0c3b0611505a	true	introspection.token.claim
1f572782-d715-4bfb-9bd8-0c3b0611505a	true	userinfo.token.claim
1f572782-d715-4bfb-9bd8-0c3b0611505a	website	user.attribute
1f572782-d715-4bfb-9bd8-0c3b0611505a	true	id.token.claim
1f572782-d715-4bfb-9bd8-0c3b0611505a	true	access.token.claim
1f572782-d715-4bfb-9bd8-0c3b0611505a	website	claim.name
1f572782-d715-4bfb-9bd8-0c3b0611505a	String	jsonType.label
3e497365-720e-46ff-893c-3d1af8405596	true	introspection.token.claim
3e497365-720e-46ff-893c-3d1af8405596	true	userinfo.token.claim
3e497365-720e-46ff-893c-3d1af8405596	updatedAt	user.attribute
3e497365-720e-46ff-893c-3d1af8405596	true	id.token.claim
3e497365-720e-46ff-893c-3d1af8405596	true	access.token.claim
3e497365-720e-46ff-893c-3d1af8405596	updated_at	claim.name
3e497365-720e-46ff-893c-3d1af8405596	long	jsonType.label
4a5aafab-e8d8-44f3-9a1a-2183adcbb59a	true	introspection.token.claim
4a5aafab-e8d8-44f3-9a1a-2183adcbb59a	true	userinfo.token.claim
4a5aafab-e8d8-44f3-9a1a-2183adcbb59a	true	id.token.claim
4a5aafab-e8d8-44f3-9a1a-2183adcbb59a	true	access.token.claim
50d92ec9-2069-4b7b-857e-f75ea9867624	true	introspection.token.claim
50d92ec9-2069-4b7b-857e-f75ea9867624	true	userinfo.token.claim
50d92ec9-2069-4b7b-857e-f75ea9867624	lastName	user.attribute
50d92ec9-2069-4b7b-857e-f75ea9867624	true	id.token.claim
50d92ec9-2069-4b7b-857e-f75ea9867624	true	access.token.claim
50d92ec9-2069-4b7b-857e-f75ea9867624	family_name	claim.name
50d92ec9-2069-4b7b-857e-f75ea9867624	String	jsonType.label
8d5305e7-350c-4e97-bb1b-41a74b4a8ff9	true	introspection.token.claim
8d5305e7-350c-4e97-bb1b-41a74b4a8ff9	true	userinfo.token.claim
8d5305e7-350c-4e97-bb1b-41a74b4a8ff9	locale	user.attribute
8d5305e7-350c-4e97-bb1b-41a74b4a8ff9	true	id.token.claim
8d5305e7-350c-4e97-bb1b-41a74b4a8ff9	true	access.token.claim
8d5305e7-350c-4e97-bb1b-41a74b4a8ff9	locale	claim.name
8d5305e7-350c-4e97-bb1b-41a74b4a8ff9	String	jsonType.label
973d24b0-657b-473e-8523-2684696567ec	true	introspection.token.claim
973d24b0-657b-473e-8523-2684696567ec	true	userinfo.token.claim
973d24b0-657b-473e-8523-2684696567ec	firstName	user.attribute
973d24b0-657b-473e-8523-2684696567ec	true	id.token.claim
973d24b0-657b-473e-8523-2684696567ec	true	access.token.claim
973d24b0-657b-473e-8523-2684696567ec	given_name	claim.name
973d24b0-657b-473e-8523-2684696567ec	String	jsonType.label
ab03c783-eb15-403d-9f62-45cef7e8c105	true	introspection.token.claim
ab03c783-eb15-403d-9f62-45cef7e8c105	true	userinfo.token.claim
ab03c783-eb15-403d-9f62-45cef7e8c105	birthdate	user.attribute
ab03c783-eb15-403d-9f62-45cef7e8c105	true	id.token.claim
ab03c783-eb15-403d-9f62-45cef7e8c105	true	access.token.claim
ab03c783-eb15-403d-9f62-45cef7e8c105	birthdate	claim.name
ab03c783-eb15-403d-9f62-45cef7e8c105	String	jsonType.label
b4baa7b2-fa42-4563-80a5-186f8b542697	true	introspection.token.claim
b4baa7b2-fa42-4563-80a5-186f8b542697	true	userinfo.token.claim
b4baa7b2-fa42-4563-80a5-186f8b542697	gender	user.attribute
b4baa7b2-fa42-4563-80a5-186f8b542697	true	id.token.claim
b4baa7b2-fa42-4563-80a5-186f8b542697	true	access.token.claim
b4baa7b2-fa42-4563-80a5-186f8b542697	gender	claim.name
b4baa7b2-fa42-4563-80a5-186f8b542697	String	jsonType.label
b6387f5b-97eb-4f05-984c-5ad0d1e5f352	true	introspection.token.claim
b6387f5b-97eb-4f05-984c-5ad0d1e5f352	true	userinfo.token.claim
b6387f5b-97eb-4f05-984c-5ad0d1e5f352	middleName	user.attribute
b6387f5b-97eb-4f05-984c-5ad0d1e5f352	true	id.token.claim
b6387f5b-97eb-4f05-984c-5ad0d1e5f352	true	access.token.claim
b6387f5b-97eb-4f05-984c-5ad0d1e5f352	middle_name	claim.name
b6387f5b-97eb-4f05-984c-5ad0d1e5f352	String	jsonType.label
bff73b72-051f-465f-8479-4f3466d91e1c	true	introspection.token.claim
bff73b72-051f-465f-8479-4f3466d91e1c	true	userinfo.token.claim
bff73b72-051f-465f-8479-4f3466d91e1c	nickname	user.attribute
bff73b72-051f-465f-8479-4f3466d91e1c	true	id.token.claim
bff73b72-051f-465f-8479-4f3466d91e1c	true	access.token.claim
bff73b72-051f-465f-8479-4f3466d91e1c	nickname	claim.name
bff73b72-051f-465f-8479-4f3466d91e1c	String	jsonType.label
cb9e4bb3-0da3-4a77-82f5-aa981e22aecf	true	introspection.token.claim
cb9e4bb3-0da3-4a77-82f5-aa981e22aecf	true	userinfo.token.claim
cb9e4bb3-0da3-4a77-82f5-aa981e22aecf	profile	user.attribute
cb9e4bb3-0da3-4a77-82f5-aa981e22aecf	true	id.token.claim
cb9e4bb3-0da3-4a77-82f5-aa981e22aecf	true	access.token.claim
cb9e4bb3-0da3-4a77-82f5-aa981e22aecf	profile	claim.name
cb9e4bb3-0da3-4a77-82f5-aa981e22aecf	String	jsonType.label
f6cf2b4a-a208-4e9f-9c74-6cf994a8d54e	true	introspection.token.claim
f6cf2b4a-a208-4e9f-9c74-6cf994a8d54e	true	userinfo.token.claim
f6cf2b4a-a208-4e9f-9c74-6cf994a8d54e	picture	user.attribute
f6cf2b4a-a208-4e9f-9c74-6cf994a8d54e	true	id.token.claim
f6cf2b4a-a208-4e9f-9c74-6cf994a8d54e	true	access.token.claim
f6cf2b4a-a208-4e9f-9c74-6cf994a8d54e	picture	claim.name
f6cf2b4a-a208-4e9f-9c74-6cf994a8d54e	String	jsonType.label
f6f3c084-eaf0-4a35-bb3a-b3119402f179	true	introspection.token.claim
f6f3c084-eaf0-4a35-bb3a-b3119402f179	true	userinfo.token.claim
f6f3c084-eaf0-4a35-bb3a-b3119402f179	username	user.attribute
f6f3c084-eaf0-4a35-bb3a-b3119402f179	true	id.token.claim
f6f3c084-eaf0-4a35-bb3a-b3119402f179	true	access.token.claim
f6f3c084-eaf0-4a35-bb3a-b3119402f179	preferred_username	claim.name
f6f3c084-eaf0-4a35-bb3a-b3119402f179	String	jsonType.label
fa667b8f-8baa-43e0-9f63-dcd0e110e97f	true	introspection.token.claim
fa667b8f-8baa-43e0-9f63-dcd0e110e97f	true	userinfo.token.claim
fa667b8f-8baa-43e0-9f63-dcd0e110e97f	zoneinfo	user.attribute
fa667b8f-8baa-43e0-9f63-dcd0e110e97f	true	id.token.claim
fa667b8f-8baa-43e0-9f63-dcd0e110e97f	true	access.token.claim
fa667b8f-8baa-43e0-9f63-dcd0e110e97f	zoneinfo	claim.name
fa667b8f-8baa-43e0-9f63-dcd0e110e97f	String	jsonType.label
3ec2188c-c0c0-4d51-84b0-80c33eed7548	true	introspection.token.claim
3ec2188c-c0c0-4d51-84b0-80c33eed7548	true	userinfo.token.claim
3ec2188c-c0c0-4d51-84b0-80c33eed7548	email	user.attribute
3ec2188c-c0c0-4d51-84b0-80c33eed7548	true	id.token.claim
3ec2188c-c0c0-4d51-84b0-80c33eed7548	true	access.token.claim
3ec2188c-c0c0-4d51-84b0-80c33eed7548	email	claim.name
3ec2188c-c0c0-4d51-84b0-80c33eed7548	String	jsonType.label
b2f5ab7a-e11f-48d5-9e6c-c38f21956555	true	introspection.token.claim
b2f5ab7a-e11f-48d5-9e6c-c38f21956555	true	userinfo.token.claim
b2f5ab7a-e11f-48d5-9e6c-c38f21956555	emailVerified	user.attribute
b2f5ab7a-e11f-48d5-9e6c-c38f21956555	true	id.token.claim
b2f5ab7a-e11f-48d5-9e6c-c38f21956555	true	access.token.claim
b2f5ab7a-e11f-48d5-9e6c-c38f21956555	email_verified	claim.name
b2f5ab7a-e11f-48d5-9e6c-c38f21956555	boolean	jsonType.label
b9209d19-681a-4d34-abf6-0d7b1910ee83	formatted	user.attribute.formatted
b9209d19-681a-4d34-abf6-0d7b1910ee83	country	user.attribute.country
b9209d19-681a-4d34-abf6-0d7b1910ee83	true	introspection.token.claim
b9209d19-681a-4d34-abf6-0d7b1910ee83	postal_code	user.attribute.postal_code
b9209d19-681a-4d34-abf6-0d7b1910ee83	true	userinfo.token.claim
b9209d19-681a-4d34-abf6-0d7b1910ee83	street	user.attribute.street
b9209d19-681a-4d34-abf6-0d7b1910ee83	true	id.token.claim
b9209d19-681a-4d34-abf6-0d7b1910ee83	region	user.attribute.region
b9209d19-681a-4d34-abf6-0d7b1910ee83	true	access.token.claim
b9209d19-681a-4d34-abf6-0d7b1910ee83	locality	user.attribute.locality
4b740443-f282-41cb-a741-8ad46a03fb98	true	introspection.token.claim
4b740443-f282-41cb-a741-8ad46a03fb98	true	userinfo.token.claim
4b740443-f282-41cb-a741-8ad46a03fb98	phoneNumber	user.attribute
4b740443-f282-41cb-a741-8ad46a03fb98	true	id.token.claim
4b740443-f282-41cb-a741-8ad46a03fb98	true	access.token.claim
4b740443-f282-41cb-a741-8ad46a03fb98	phone_number	claim.name
4b740443-f282-41cb-a741-8ad46a03fb98	String	jsonType.label
d7bd5009-2f2e-4b76-b67f-e5d4c4549fec	true	introspection.token.claim
d7bd5009-2f2e-4b76-b67f-e5d4c4549fec	true	userinfo.token.claim
d7bd5009-2f2e-4b76-b67f-e5d4c4549fec	phoneNumberVerified	user.attribute
d7bd5009-2f2e-4b76-b67f-e5d4c4549fec	true	id.token.claim
d7bd5009-2f2e-4b76-b67f-e5d4c4549fec	true	access.token.claim
d7bd5009-2f2e-4b76-b67f-e5d4c4549fec	phone_number_verified	claim.name
d7bd5009-2f2e-4b76-b67f-e5d4c4549fec	boolean	jsonType.label
4199b55c-79e9-485f-97d7-f7830634cfaa	true	introspection.token.claim
4199b55c-79e9-485f-97d7-f7830634cfaa	true	multivalued
4199b55c-79e9-485f-97d7-f7830634cfaa	foo	user.attribute
4199b55c-79e9-485f-97d7-f7830634cfaa	true	access.token.claim
4199b55c-79e9-485f-97d7-f7830634cfaa	realm_access.roles	claim.name
4199b55c-79e9-485f-97d7-f7830634cfaa	String	jsonType.label
a8d6f5b6-25e7-4e6d-bee8-d4f83e2f3ed2	true	introspection.token.claim
a8d6f5b6-25e7-4e6d-bee8-d4f83e2f3ed2	true	multivalued
a8d6f5b6-25e7-4e6d-bee8-d4f83e2f3ed2	foo	user.attribute
a8d6f5b6-25e7-4e6d-bee8-d4f83e2f3ed2	true	access.token.claim
a8d6f5b6-25e7-4e6d-bee8-d4f83e2f3ed2	resource_access.${client_id}.roles	claim.name
a8d6f5b6-25e7-4e6d-bee8-d4f83e2f3ed2	String	jsonType.label
d808fa36-8a37-447c-ac2f-daf759014ef8	true	introspection.token.claim
d808fa36-8a37-447c-ac2f-daf759014ef8	true	access.token.claim
f0635c55-fb6d-4cda-bf58-f1999818e0a7	true	introspection.token.claim
f0635c55-fb6d-4cda-bf58-f1999818e0a7	true	access.token.claim
899fb5ca-7bb8-4264-85e8-76ecc4b7b9b9	true	introspection.token.claim
899fb5ca-7bb8-4264-85e8-76ecc4b7b9b9	true	userinfo.token.claim
899fb5ca-7bb8-4264-85e8-76ecc4b7b9b9	username	user.attribute
899fb5ca-7bb8-4264-85e8-76ecc4b7b9b9	true	id.token.claim
899fb5ca-7bb8-4264-85e8-76ecc4b7b9b9	true	access.token.claim
899fb5ca-7bb8-4264-85e8-76ecc4b7b9b9	upn	claim.name
899fb5ca-7bb8-4264-85e8-76ecc4b7b9b9	String	jsonType.label
b5201c8b-728f-492a-94d7-9b9dc953889c	true	introspection.token.claim
b5201c8b-728f-492a-94d7-9b9dc953889c	true	multivalued
b5201c8b-728f-492a-94d7-9b9dc953889c	foo	user.attribute
b5201c8b-728f-492a-94d7-9b9dc953889c	true	id.token.claim
b5201c8b-728f-492a-94d7-9b9dc953889c	true	access.token.claim
b5201c8b-728f-492a-94d7-9b9dc953889c	groups	claim.name
b5201c8b-728f-492a-94d7-9b9dc953889c	String	jsonType.label
b94bb6a9-aaef-4e8b-9657-7c935fb95ee1	true	introspection.token.claim
b94bb6a9-aaef-4e8b-9657-7c935fb95ee1	true	id.token.claim
b94bb6a9-aaef-4e8b-9657-7c935fb95ee1	true	access.token.claim
90f78d4d-a002-4727-91b2-e5ab6855b94b	AUTH_TIME	user.session.note
90f78d4d-a002-4727-91b2-e5ab6855b94b	true	introspection.token.claim
90f78d4d-a002-4727-91b2-e5ab6855b94b	true	id.token.claim
90f78d4d-a002-4727-91b2-e5ab6855b94b	true	access.token.claim
90f78d4d-a002-4727-91b2-e5ab6855b94b	auth_time	claim.name
90f78d4d-a002-4727-91b2-e5ab6855b94b	long	jsonType.label
c35f65dd-6c96-4d37-87cf-df4a593ea212	true	introspection.token.claim
c35f65dd-6c96-4d37-87cf-df4a593ea212	true	access.token.claim
a1084ac4-4f10-4784-8a97-9dae03e2731e	clientAddress	user.session.note
a1084ac4-4f10-4784-8a97-9dae03e2731e	true	introspection.token.claim
a1084ac4-4f10-4784-8a97-9dae03e2731e	true	id.token.claim
a1084ac4-4f10-4784-8a97-9dae03e2731e	true	access.token.claim
a1084ac4-4f10-4784-8a97-9dae03e2731e	clientAddress	claim.name
a1084ac4-4f10-4784-8a97-9dae03e2731e	String	jsonType.label
a2d6c03a-4ec8-4107-a340-946c49df816d	client_id	user.session.note
a2d6c03a-4ec8-4107-a340-946c49df816d	true	introspection.token.claim
a2d6c03a-4ec8-4107-a340-946c49df816d	true	id.token.claim
a2d6c03a-4ec8-4107-a340-946c49df816d	true	access.token.claim
a2d6c03a-4ec8-4107-a340-946c49df816d	client_id	claim.name
a2d6c03a-4ec8-4107-a340-946c49df816d	String	jsonType.label
e40bcd7b-8d94-45e7-bc3e-b511c3fad1af	clientHost	user.session.note
e40bcd7b-8d94-45e7-bc3e-b511c3fad1af	true	introspection.token.claim
e40bcd7b-8d94-45e7-bc3e-b511c3fad1af	true	id.token.claim
e40bcd7b-8d94-45e7-bc3e-b511c3fad1af	true	access.token.claim
e40bcd7b-8d94-45e7-bc3e-b511c3fad1af	clientHost	claim.name
e40bcd7b-8d94-45e7-bc3e-b511c3fad1af	String	jsonType.label
cd34b6f3-c015-4d75-aca3-d0b9d4792f24	true	introspection.token.claim
cd34b6f3-c015-4d75-aca3-d0b9d4792f24	true	multivalued
cd34b6f3-c015-4d75-aca3-d0b9d4792f24	true	id.token.claim
cd34b6f3-c015-4d75-aca3-d0b9d4792f24	true	access.token.claim
cd34b6f3-c015-4d75-aca3-d0b9d4792f24	organization	claim.name
cd34b6f3-c015-4d75-aca3-d0b9d4792f24	String	jsonType.label
e0d06ce0-3eb2-4155-90ba-5e74659614d0	true	introspection.token.claim
e0d06ce0-3eb2-4155-90ba-5e74659614d0	true	userinfo.token.claim
e0d06ce0-3eb2-4155-90ba-5e74659614d0	locale	user.attribute
e0d06ce0-3eb2-4155-90ba-5e74659614d0	true	id.token.claim
e0d06ce0-3eb2-4155-90ba-5e74659614d0	true	access.token.claim
e0d06ce0-3eb2-4155-90ba-5e74659614d0	locale	claim.name
e0d06ce0-3eb2-4155-90ba-5e74659614d0	String	jsonType.label
\.


--
-- Data for Name: realm; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.realm (id, access_code_lifespan, user_action_lifespan, access_token_lifespan, account_theme, admin_theme, email_theme, enabled, events_enabled, events_expiration, login_theme, name, not_before, password_policy, registration_allowed, remember_me, reset_password_allowed, social, ssl_required, sso_idle_timeout, sso_max_lifespan, update_profile_on_soc_login, verify_email, master_admin_client, login_lifespan, internationalization_enabled, default_locale, reg_email_as_username, admin_events_enabled, admin_events_details_enabled, edit_username_allowed, otp_policy_counter, otp_policy_window, otp_policy_period, otp_policy_digits, otp_policy_alg, otp_policy_type, browser_flow, registration_flow, direct_grant_flow, reset_credentials_flow, client_auth_flow, offline_session_idle_timeout, revoke_refresh_token, access_token_life_implicit, login_with_email_allowed, duplicate_emails_allowed, docker_auth_flow, refresh_token_max_reuse, allow_user_managed_access, sso_max_lifespan_remember_me, sso_idle_timeout_remember_me, default_role) FROM stdin;
4d0f72ca-22f7-4629-8072-19b75e031b32	60	300	60	\N	\N	\N	t	f	0	\N	master	0	\N	f	f	f	f	EXTERNAL	1800	36000	f	f	baf52920-6502-4bac-8a7f-07f0eca01bfb	1800	f	\N	f	f	f	f	0	1	30	6	HmacSHA1	totp	889b5e16-e68f-47b8-ae11-ac59da4bebf8	c5634811-e948-4718-a862-f3fed28bc6fd	e6130b65-d49d-4795-9cdb-03f191038166	4aa79305-39fe-4f91-a30d-029c4ede6981	6b282ed2-f651-491e-a1a9-e18ebe9d730a	2592000	f	900	t	f	938a411b-fefe-4067-9366-b1edb7ee4a2a	0	f	0	0	0b483fe7-0d0b-49de-921c-d78c14f19eef
f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	60	300	300	\N	\N	\N	t	f	0	\N	metamapa	0	\N	t	f	t	f	EXTERNAL	1800	36000	f	t	3bacaa5d-8396-4880-a518-57921bd5c427	1800	t	es	f	f	f	f	0	1	30	6	HmacSHA1	totp	ec5ae1d7-e427-4c44-89a1-3a5437de38c2	b665bbe0-1944-4633-8331-d93911cce564	82d84efa-4d5b-41a9-b3c6-3e358883d5e0	00072729-f711-4922-827e-a8d4a9513fd0	68bc5226-e09e-46ec-891c-33b5752a8e8a	2592000	f	900	t	f	85881d53-d374-4d8b-8711-c2bdbd5345a3	0	f	0	0	2bc2ae90-0c09-4b47-8019-605789ea3a78
\.


--
-- Data for Name: realm_attribute; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.realm_attribute (name, realm_id, value) FROM stdin;
_browser_header.contentSecurityPolicyReportOnly	4d0f72ca-22f7-4629-8072-19b75e031b32	
_browser_header.xContentTypeOptions	4d0f72ca-22f7-4629-8072-19b75e031b32	nosniff
_browser_header.referrerPolicy	4d0f72ca-22f7-4629-8072-19b75e031b32	no-referrer
_browser_header.xRobotsTag	4d0f72ca-22f7-4629-8072-19b75e031b32	none
_browser_header.xFrameOptions	4d0f72ca-22f7-4629-8072-19b75e031b32	SAMEORIGIN
_browser_header.contentSecurityPolicy	4d0f72ca-22f7-4629-8072-19b75e031b32	frame-src 'self'; frame-ancestors 'self'; object-src 'none';
_browser_header.strictTransportSecurity	4d0f72ca-22f7-4629-8072-19b75e031b32	max-age=31536000; includeSubDomains
bruteForceProtected	4d0f72ca-22f7-4629-8072-19b75e031b32	false
permanentLockout	4d0f72ca-22f7-4629-8072-19b75e031b32	false
maxTemporaryLockouts	4d0f72ca-22f7-4629-8072-19b75e031b32	0
bruteForceStrategy	4d0f72ca-22f7-4629-8072-19b75e031b32	MULTIPLE
maxFailureWaitSeconds	4d0f72ca-22f7-4629-8072-19b75e031b32	900
minimumQuickLoginWaitSeconds	4d0f72ca-22f7-4629-8072-19b75e031b32	60
waitIncrementSeconds	4d0f72ca-22f7-4629-8072-19b75e031b32	60
quickLoginCheckMilliSeconds	4d0f72ca-22f7-4629-8072-19b75e031b32	1000
maxDeltaTimeSeconds	4d0f72ca-22f7-4629-8072-19b75e031b32	43200
failureFactor	4d0f72ca-22f7-4629-8072-19b75e031b32	30
realmReusableOtpCode	4d0f72ca-22f7-4629-8072-19b75e031b32	false
firstBrokerLoginFlowId	4d0f72ca-22f7-4629-8072-19b75e031b32	f64bd5f2-b355-4bb2-9b4d-87805bb29af3
displayName	4d0f72ca-22f7-4629-8072-19b75e031b32	Keycloak
displayNameHtml	4d0f72ca-22f7-4629-8072-19b75e031b32	<div class="kc-logo-text"><span>Keycloak</span></div>
defaultSignatureAlgorithm	4d0f72ca-22f7-4629-8072-19b75e031b32	RS256
offlineSessionMaxLifespanEnabled	4d0f72ca-22f7-4629-8072-19b75e031b32	false
offlineSessionMaxLifespan	4d0f72ca-22f7-4629-8072-19b75e031b32	5184000
_browser_header.contentSecurityPolicyReportOnly	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	
_browser_header.xContentTypeOptions	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	nosniff
_browser_header.referrerPolicy	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	no-referrer
_browser_header.xRobotsTag	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	none
_browser_header.xFrameOptions	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	SAMEORIGIN
_browser_header.contentSecurityPolicy	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	frame-src 'self'; frame-ancestors 'self'; object-src 'none';
_browser_header.strictTransportSecurity	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	max-age=31536000; includeSubDomains
bruteForceProtected	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	false
permanentLockout	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	false
maxTemporaryLockouts	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	0
bruteForceStrategy	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	MULTIPLE
maxFailureWaitSeconds	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	900
minimumQuickLoginWaitSeconds	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	60
waitIncrementSeconds	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	60
quickLoginCheckMilliSeconds	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	1000
maxDeltaTimeSeconds	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	43200
failureFactor	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	30
realmReusableOtpCode	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	false
defaultSignatureAlgorithm	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	RS256
offlineSessionMaxLifespanEnabled	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	false
offlineSessionMaxLifespan	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	5184000
actionTokenGeneratedByAdminLifespan	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	43200
actionTokenGeneratedByUserLifespan	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	300
oauth2DeviceCodeLifespan	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	600
oauth2DevicePollingInterval	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	5
webAuthnPolicyRpEntityName	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	keycloak
webAuthnPolicySignatureAlgorithms	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	ES256,RS256
webAuthnPolicyRpId	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	
webAuthnPolicyAttestationConveyancePreference	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	not specified
webAuthnPolicyAuthenticatorAttachment	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	not specified
webAuthnPolicyRequireResidentKey	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	not specified
webAuthnPolicyUserVerificationRequirement	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	not specified
webAuthnPolicyCreateTimeout	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	0
webAuthnPolicyAvoidSameAuthenticatorRegister	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	false
webAuthnPolicyRpEntityNamePasswordless	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	keycloak
webAuthnPolicySignatureAlgorithmsPasswordless	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	ES256,RS256
webAuthnPolicyRpIdPasswordless	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	
webAuthnPolicyAttestationConveyancePreferencePasswordless	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	not specified
webAuthnPolicyAuthenticatorAttachmentPasswordless	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	not specified
webAuthnPolicyRequireResidentKeyPasswordless	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	Yes
webAuthnPolicyUserVerificationRequirementPasswordless	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	required
webAuthnPolicyCreateTimeoutPasswordless	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	0
webAuthnPolicyAvoidSameAuthenticatorRegisterPasswordless	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	false
cibaBackchannelTokenDeliveryMode	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	poll
cibaExpiresIn	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	120
cibaInterval	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	5
cibaAuthRequestedUserHint	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	login_hint
parRequestUriLifespan	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	60
firstBrokerLoginFlowId	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	0028e96b-9167-4f91-b028-241632382b45
organizationsEnabled	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	false
adminPermissionsEnabled	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	false
verifiableCredentialsEnabled	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	false
clientSessionIdleTimeout	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	0
clientSessionMaxLifespan	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	0
clientOfflineSessionIdleTimeout	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	0
clientOfflineSessionMaxLifespan	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	0
client-policies.profiles	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	{"profiles":[]}
client-policies.policies	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	{"policies":[]}
frontendUrl	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	
saml.signature.algorithm	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	
acr.loa.map	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	{}
displayName	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	Metamapa
displayNameHtml	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	<div class="kc-logo-text"><span>Metamapa</span></div>
\.


--
-- Data for Name: realm_default_groups; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.realm_default_groups (realm_id, group_id) FROM stdin;
\.


--
-- Data for Name: realm_enabled_event_types; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.realm_enabled_event_types (realm_id, value) FROM stdin;
\.


--
-- Data for Name: realm_events_listeners; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.realm_events_listeners (realm_id, value) FROM stdin;
4d0f72ca-22f7-4629-8072-19b75e031b32	jboss-logging
f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	jboss-logging
\.


--
-- Data for Name: realm_localizations; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.realm_localizations (realm_id, locale, texts) FROM stdin;
\.


--
-- Data for Name: realm_required_credential; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.realm_required_credential (type, form_label, input, secret, realm_id) FROM stdin;
password	password	t	t	4d0f72ca-22f7-4629-8072-19b75e031b32
password	password	t	t	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a
\.


--
-- Data for Name: realm_smtp_config; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.realm_smtp_config (realm_id, value, name) FROM stdin;
f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a		allowutf8
f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a		replyToDisplayName
f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	false	debug
f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	false	starttls
f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a		auth
f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	1025	port
f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a		replyTo
f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	mailpit	host
f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	admin@metamapa.com	from
f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	Registro Metamapa	fromDisplayName
f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a		envelopeFrom
f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	false	ssl
\.


--
-- Data for Name: realm_supported_locales; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.realm_supported_locales (realm_id, value) FROM stdin;
f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	en
f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	es
\.


--
-- Data for Name: redirect_uris; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.redirect_uris (client_id, value) FROM stdin;
46844015-afaa-4a34-b167-372e97c64854	/realms/master/account/*
2fc5a99d-73dd-4037-a9b4-483abbb21025	/realms/master/account/*
3bc10d46-f019-4520-867f-a08bd65d35fc	/admin/master/console/*
15d81b0f-9e39-4efa-922b-e92cda71445b	/realms/metamapa/account/*
0b77f33f-e3a6-4af8-8ee0-bcc58aed148c	/realms/metamapa/account/*
d8c9aba6-f739-47ab-ad8d-1eade4d9c355	/admin/metamapa/console/*
5a3aacb6-d697-4661-99bd-0587d2820ca3	https://cliente-dev.metamapa.com/*
\.


--
-- Data for Name: required_action_config; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.required_action_config (required_action_id, value, name) FROM stdin;
\.


--
-- Data for Name: required_action_provider; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.required_action_provider (id, alias, name, realm_id, enabled, default_action, provider_id, priority) FROM stdin;
833706ff-7e8f-4f24-901c-3b0d01a786a9	VERIFY_EMAIL	Verify Email	4d0f72ca-22f7-4629-8072-19b75e031b32	t	f	VERIFY_EMAIL	50
456fbb80-ac10-464e-b8d2-c8a5fdcd22f6	UPDATE_PROFILE	Update Profile	4d0f72ca-22f7-4629-8072-19b75e031b32	t	f	UPDATE_PROFILE	40
708498ea-2a62-48fc-8d5e-63cb7b0bf814	CONFIGURE_TOTP	Configure OTP	4d0f72ca-22f7-4629-8072-19b75e031b32	t	f	CONFIGURE_TOTP	10
15081743-54a1-42ac-ad55-f7b8133c567c	UPDATE_PASSWORD	Update Password	4d0f72ca-22f7-4629-8072-19b75e031b32	t	f	UPDATE_PASSWORD	30
77f849d5-5c58-45a0-991b-0b7cd2595126	TERMS_AND_CONDITIONS	Terms and Conditions	4d0f72ca-22f7-4629-8072-19b75e031b32	f	f	TERMS_AND_CONDITIONS	20
c2f79f04-3722-451e-bcee-4335b493e245	delete_account	Delete Account	4d0f72ca-22f7-4629-8072-19b75e031b32	f	f	delete_account	60
4a02534e-fe4b-41fc-a719-1b57209e9cb2	delete_credential	Delete Credential	4d0f72ca-22f7-4629-8072-19b75e031b32	t	f	delete_credential	110
d4951abd-8abc-47d4-aff3-b5c199b76ea9	update_user_locale	Update User Locale	4d0f72ca-22f7-4629-8072-19b75e031b32	t	f	update_user_locale	1000
65f41b9d-086f-482b-afbd-1ca9d2a9d133	UPDATE_EMAIL	Update Email	4d0f72ca-22f7-4629-8072-19b75e031b32	f	f	UPDATE_EMAIL	70
ff7e7f4b-0d33-4534-b26b-51e3a89422b7	CONFIGURE_RECOVERY_AUTHN_CODES	Recovery Authentication Codes	4d0f72ca-22f7-4629-8072-19b75e031b32	t	f	CONFIGURE_RECOVERY_AUTHN_CODES	130
a66960ea-ebdb-47a5-bc02-dc9c12a52700	webauthn-register	Webauthn Register	4d0f72ca-22f7-4629-8072-19b75e031b32	t	f	webauthn-register	80
695308aa-cd79-470b-b5f9-119a4b51ba50	webauthn-register-passwordless	Webauthn Register Passwordless	4d0f72ca-22f7-4629-8072-19b75e031b32	t	f	webauthn-register-passwordless	90
738726e2-3491-41a3-9db9-d3fc7cb064ce	VERIFY_PROFILE	Verify Profile	4d0f72ca-22f7-4629-8072-19b75e031b32	t	f	VERIFY_PROFILE	100
3b3e2a4e-9e5d-4f2d-90c2-1ef2daa1a51d	idp_link	Linking Identity Provider	4d0f72ca-22f7-4629-8072-19b75e031b32	t	f	idp_link	120
ea6e811b-c8f5-44b9-940e-2e7e036662fe	delete_credential	Delete Credential	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	t	f	delete_credential	110
4ad5f5a3-2fb0-4916-b2c3-a3ec5de3e76e	update_user_locale	Update User Locale	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	t	f	update_user_locale	1000
5f024237-d4ad-46c4-a62e-362dcff5b004	CONFIGURE_RECOVERY_AUTHN_CODES	Recovery Authentication Codes	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	t	f	CONFIGURE_RECOVERY_AUTHN_CODES	130
2f7ddef0-1d3e-4e5e-90c6-1b41861a85d4	idp_link	Linking Identity Provider	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	t	f	idp_link	120
c2907cd3-fb5a-4331-abf1-14b8ece8eb40	webauthn-register-passwordless	Webauthn Register Passwordless	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	t	f	webauthn-register-passwordless	100
c6b6639a-e837-4114-9cdb-bc815cb7098c	webauthn-register	Webauthn Register	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	t	f	webauthn-register	90
4c6fae77-31f8-400a-9c79-593581c03683	UPDATE_EMAIL	Update Email	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	f	f	UPDATE_EMAIL	80
9d45b78d-1aca-452b-9bde-a3a505d7e179	delete_account	Delete Account	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	f	f	delete_account	70
adf2c1bc-d6e2-4749-9420-f99d86180bad	VERIFY_EMAIL	Verify Email	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	t	f	VERIFY_EMAIL	60
42050ff8-a673-4f26-b23d-015a12c2f6b9	UPDATE_PROFILE	Update Profile	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	t	f	UPDATE_PROFILE	50
d45d4a11-3473-494e-ba3a-6462dcc298cb	UPDATE_PASSWORD	Update Password	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	t	f	UPDATE_PASSWORD	40
dfd5e59e-c862-40fc-92c3-1f2ec5a03b1a	TERMS_AND_CONDITIONS	Terms and Conditions	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	f	f	TERMS_AND_CONDITIONS	30
192eb09e-f021-4987-a016-30ec246a63ba	CONFIGURE_TOTP	Configure OTP	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	t	f	CONFIGURE_TOTP	20
b1907f9a-caec-4491-ac21-b21449fd711b	VERIFY_PROFILE	Verify Profile	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	t	f	VERIFY_PROFILE	10
\.


--
-- Data for Name: resource_attribute; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.resource_attribute (id, name, value, resource_id) FROM stdin;
\.


--
-- Data for Name: resource_policy; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.resource_policy (resource_id, policy_id) FROM stdin;
\.


--
-- Data for Name: resource_scope; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.resource_scope (resource_id, scope_id) FROM stdin;
\.


--
-- Data for Name: resource_server; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.resource_server (id, allow_rs_remote_mgmt, policy_enforce_mode, decision_strategy) FROM stdin;
\.


--
-- Data for Name: resource_server_perm_ticket; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.resource_server_perm_ticket (id, owner, requester, created_timestamp, granted_timestamp, resource_id, scope_id, resource_server_id, policy_id) FROM stdin;
\.


--
-- Data for Name: resource_server_policy; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.resource_server_policy (id, name, description, type, decision_strategy, logic, resource_server_id, owner) FROM stdin;
\.


--
-- Data for Name: resource_server_resource; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.resource_server_resource (id, name, type, icon_uri, owner, resource_server_id, owner_managed_access, display_name) FROM stdin;
\.


--
-- Data for Name: resource_server_scope; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.resource_server_scope (id, name, icon_uri, resource_server_id, display_name) FROM stdin;
\.


--
-- Data for Name: resource_uris; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.resource_uris (resource_id, value) FROM stdin;
\.


--
-- Data for Name: revoked_token; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.revoked_token (id, expire) FROM stdin;
\.


--
-- Data for Name: role_attribute; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.role_attribute (id, role_id, name, value) FROM stdin;
\.


--
-- Data for Name: scope_mapping; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.scope_mapping (client_id, role_id) FROM stdin;
2fc5a99d-73dd-4037-a9b4-483abbb21025	a62d6065-19b6-4365-b055-d27bc750f46d
2fc5a99d-73dd-4037-a9b4-483abbb21025	678e27f6-043b-47f9-b1c4-d04b5f04380e
0b77f33f-e3a6-4af8-8ee0-bcc58aed148c	0e08e27a-a621-4aaf-83df-775c7c90885d
0b77f33f-e3a6-4af8-8ee0-bcc58aed148c	01c14ac4-d5a9-4303-92fe-e826ec7caf33
\.


--
-- Data for Name: scope_policy; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.scope_policy (scope_id, policy_id) FROM stdin;
\.


--
-- Data for Name: server_config; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.server_config (server_config_key, value, version) FROM stdin;
crt_jgroups	{"prvKey":"MIIEpAIBAAKCAQEAxsNZTSzQeV7xu6o04l1QtX5JjGOF6tt6IXKBX0vfmX72mfwG/KiIUl9p7Hk6fCA9jgUmRKTEWt56vz+Qq6eBzdC7jo7gI2XoYnxPvIIO0++MhGE80OBpWyUZiI52Fxwlpb8bm9BPnFqaQfwMWXFnF1P/pt9eYHAnxNw+SjHkpvSqN/mHBHpXETNHCphiIYWLtx9ha+0zn1+b8ZIsFKIV9F3vuBVZ5VSVQMrvFUYEAVWQFUh8WDNMU/h+5GAiA5fmcgimjT1EWFzV/h2jrZBuB4hB757IQBdGsJl5q/bxEr21pc/7I76dG2tFyPh7cWUOv3stnh1vUBDsbE72mZDgewIDAQABAoIBADb5iAUa/IxdUNH9mUP02GJijBgq3LrhOo3uvE6tzyoG3lEnzozqVk4mOsdfnmf/iNbzoKqCwhZ6C4xDGhIIMhRJg97BsMfJo3U9+dXjSROgYYap2GbTcwB1KfNFp+7rZ5RI3+uAOcy+mITgoE/K2F8w6fhvNozI6I7/9bCSzTHJ5FN2PXwFN1l0rRkDDJs2eqiI4RcRbZsBW2dgIwZx+MqlRhHRb4MI3eB4sUQ1E2b2c5XzhrVecDN6p6iXi0rbp2hNj0BWgQlehV9Nr8gWCnM+Tdv+qZX72k3DcqLQrTdx71aAxgtiCK0RvQB0V3SZGmmXVvZMTgEbMYXgAnv/e50CgYEA422RWj9Xk4uYRReelNe1M6ylk61AvGfe6qK44ihBB3ck5S0mP43ToJpbmp8JIK/esrDmvuFH4SpWuH94pnneUtDsB3jQXlOaenBZG6UE5+ulWP3atTeEEYPVUybFWiyFiczCzh4FAipcyE0B4UnuQQnCxqXpSmra0NP26kFMCY8CgYEA37vfm0WEj2JwXp8TgteruZEfp68lLefJQCpllnYtToOTxWqieytXydh/9NRgcOS0lN1vbEmE7V7ZbLIY9spfoXwNuI1QfCBY/WQwWE0LPpJzwO/We4UtALalLFQDW4Kvhw4L3JxsTWXj2+aPASAlxdrPjIx/hzwfDqof0dGxDFUCgYEAr3KRVWvUJdDlETgdcHnQIiMoQPrBHBeNkrkho+al9Bpn7hycix7gid9Kl8fkhMDoLjXmbI7iosPEzuQXsWYGqyDdVQ5QwNQCMj6Fn5v4YuoZTsPXe0Fuswxe/5zDVsNN6XZ7OgNSnc8McMFnl+Mu2CGtjw3jITO5xqweqazh+eUCgYAiyKW6ETPLywUnYNn6tKcpIYvnWQ6RtYCPbkf+/X6Lv18hCTQbrCBo7DTwjngz9QqyPj8NedylvuJUyNeivtHhXFURxT6nHaxYMNRnVgsSflhqvZ798zWM79h8LM+c0ZOSjrd/Y/5ehiHH1W+UQDg/K4arFkjZcJpvgDmUOGKrRQKBgQCBQgYJni3QeAy/6WFYfgBYvhDuk9vN4Bo3IMgh6XtT6+17tAVB3/MFHMnTrj8/jbOHK6WUKrO/B0C35iMqZ70lUeHlbQb41Hh1zRY30L9Uhfs7ZX4sBLlOKWg4YRGm5YFuPms9nbHrTLV9WOsCDyTBX5FxsL/CwzuJ/LCTQl7QNQ==","pubKey":"MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAxsNZTSzQeV7xu6o04l1QtX5JjGOF6tt6IXKBX0vfmX72mfwG/KiIUl9p7Hk6fCA9jgUmRKTEWt56vz+Qq6eBzdC7jo7gI2XoYnxPvIIO0++MhGE80OBpWyUZiI52Fxwlpb8bm9BPnFqaQfwMWXFnF1P/pt9eYHAnxNw+SjHkpvSqN/mHBHpXETNHCphiIYWLtx9ha+0zn1+b8ZIsFKIV9F3vuBVZ5VSVQMrvFUYEAVWQFUh8WDNMU/h+5GAiA5fmcgimjT1EWFzV/h2jrZBuB4hB757IQBdGsJl5q/bxEr21pc/7I76dG2tFyPh7cWUOv3stnh1vUBDsbE72mZDgewIDAQAB","crt":"MIICnTCCAYUCBgGaifBqkjANBgkqhkiG9w0BAQsFADASMRAwDgYDVQQDDAdqZ3JvdXBzMB4XDTI1MTExNTIzNTIwNVoXDTI2MDExNDIzNTM0NVowEjEQMA4GA1UEAwwHamdyb3VwczCCASIwDQYJKoZIhvcNAQEBBQADggEPADCCAQoCggEBAMbDWU0s0Hle8buqNOJdULV+SYxjherbeiFygV9L35l+9pn8BvyoiFJfaex5OnwgPY4FJkSkxFreer8/kKungc3Qu46O4CNl6GJ8T7yCDtPvjIRhPNDgaVslGYiOdhccJaW/G5vQT5xamkH8DFlxZxdT/6bfXmBwJ8TcPkox5Kb0qjf5hwR6VxEzRwqYYiGFi7cfYWvtM59fm/GSLBSiFfRd77gVWeVUlUDK7xVGBAFVkBVIfFgzTFP4fuRgIgOX5nIIpo09RFhc1f4do62QbgeIQe+eyEAXRrCZeav28RK9taXP+yO+nRtrRcj4e3FlDr97LZ4db1AQ7GxO9pmQ4HsCAwEAATANBgkqhkiG9w0BAQsFAAOCAQEAeeHD8mTy6rq5/q7FPetkmHJYNITI65KMKMFPXdockvQH/6ZEuphml0wbKYXBqnAPVknVtBrgDf2dR4gm0dEE8POmhDOoNEkLzCqXfUewi/lXoawrYOUcxcn2nF2YnWh0DgzNpyItkRCVf748MiSX7MqEQ5helcY0X0w1llvc5W73zK1GPWDRgL9bU62JwguKLYl3SvUvndkLTmMGeBD/SEIwe1A8z+3+HSzFcCyN1DWn1Em1T2gixaTEUnkl38beUSs59IszbqeRifHvGjX0oS/TVz7331bXlQ8YEPeCw9W31ZIJ2Fp5bphmk1EeiNPLsWW+WsbvwSykEQ854BcR3Q==","alias":"1703a67a-8394-4343-9719-4a33ac3ab1de","generatedMillis":1763250826082}	0
JGROUPS_ADDRESS_SEQUENCE	4	4
\.


--
-- Data for Name: user_attribute; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.user_attribute (name, value, user_id, id, long_value_hash, long_value_hash_lower_case, long_value) FROM stdin;
\.


--
-- Data for Name: user_consent; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.user_consent (id, client_id, user_id, created_date, last_updated_date, client_storage_provider, external_client_id) FROM stdin;
\.


--
-- Data for Name: user_consent_client_scope; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.user_consent_client_scope (user_consent_id, scope_id) FROM stdin;
\.


--
-- Data for Name: user_entity; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.user_entity (id, email, email_constraint, email_verified, enabled, federation_link, first_name, last_name, realm_id, username, created_timestamp, service_account_client_link, not_before) FROM stdin;
2e833ed8-04a5-493e-8138-5ae54f27fdd7	fmaqueda@frba.utn.edu.ar	fmaqueda@frba.utn.edu.ar	t	t	\N	Fernando Daniel	Maqueda	f9fd75aa-a315-4a93-ba9f-5bf8c1c9b03a	fmaqueda	1763253745390	\N	0
92546fa8-469f-4f87-9613-6441e211f934	dev@metamapa.com	dev@metamapa.com	f	t	\N	\N	\N	4d0f72ca-22f7-4629-8072-19b75e031b32	dev	1763251131641	\N	0
\.


--
-- Data for Name: user_federation_config; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.user_federation_config (user_federation_provider_id, value, name) FROM stdin;
\.


--
-- Data for Name: user_federation_mapper; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.user_federation_mapper (id, name, federation_provider_id, federation_mapper_type, realm_id) FROM stdin;
\.


--
-- Data for Name: user_federation_mapper_config; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.user_federation_mapper_config (user_federation_mapper_id, value, name) FROM stdin;
\.


--
-- Data for Name: user_federation_provider; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.user_federation_provider (id, changed_sync_period, display_name, full_sync_period, last_sync, priority, provider_name, realm_id) FROM stdin;
\.


--
-- Data for Name: user_group_membership; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.user_group_membership (group_id, user_id, membership_type) FROM stdin;
\.


--
-- Data for Name: user_required_action; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.user_required_action (user_id, required_action) FROM stdin;
\.


--
-- Data for Name: user_role_mapping; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.user_role_mapping (role_id, user_id) FROM stdin;
0b483fe7-0d0b-49de-921c-d78c14f19eef	92546fa8-469f-4f87-9613-6441e211f934
8165480b-2bde-4d33-b943-f85a20669068	92546fa8-469f-4f87-9613-6441e211f934
2bc2ae90-0c09-4b47-8019-605789ea3a78	2e833ed8-04a5-493e-8138-5ae54f27fdd7
\.


--
-- Data for Name: web_origins; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.web_origins (client_id, value) FROM stdin;
3bc10d46-f019-4520-867f-a08bd65d35fc	+
d8c9aba6-f739-47ab-ad8d-1eade4d9c355	+
5a3aacb6-d697-4661-99bd-0587d2820ca3	https://cliente-dev.metamapa.com
\.


--
-- Data for Name: workflow_state; Type: TABLE DATA; Schema: public; Owner: keycloak
--

COPY public.workflow_state (execution_id, resource_id, workflow_id, workflow_provider_id, resource_type, scheduled_step_id, scheduled_step_timestamp) FROM stdin;
\.


--
-- Name: org_domain ORG_DOMAIN_pkey; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.org_domain
    ADD CONSTRAINT "ORG_DOMAIN_pkey" PRIMARY KEY (id, name);


--
-- Name: org ORG_pkey; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.org
    ADD CONSTRAINT "ORG_pkey" PRIMARY KEY (id);


--
-- Name: server_config SERVER_CONFIG_pkey; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.server_config
    ADD CONSTRAINT "SERVER_CONFIG_pkey" PRIMARY KEY (server_config_key);


--
-- Name: keycloak_role UK_J3RWUVD56ONTGSUHOGM184WW2-2; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.keycloak_role
    ADD CONSTRAINT "UK_J3RWUVD56ONTGSUHOGM184WW2-2" UNIQUE (name, client_realm_constraint);


--
-- Name: client_auth_flow_bindings c_cli_flow_bind; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.client_auth_flow_bindings
    ADD CONSTRAINT c_cli_flow_bind PRIMARY KEY (client_id, binding_name);


--
-- Name: client_scope_client c_cli_scope_bind; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.client_scope_client
    ADD CONSTRAINT c_cli_scope_bind PRIMARY KEY (client_id, scope_id);


--
-- Name: client_initial_access cnstr_client_init_acc_pk; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.client_initial_access
    ADD CONSTRAINT cnstr_client_init_acc_pk PRIMARY KEY (id);


--
-- Name: realm_default_groups con_group_id_def_groups; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.realm_default_groups
    ADD CONSTRAINT con_group_id_def_groups UNIQUE (group_id);


--
-- Name: broker_link constr_broker_link_pk; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.broker_link
    ADD CONSTRAINT constr_broker_link_pk PRIMARY KEY (identity_provider, user_id);


--
-- Name: component_config constr_component_config_pk; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.component_config
    ADD CONSTRAINT constr_component_config_pk PRIMARY KEY (id);


--
-- Name: component constr_component_pk; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.component
    ADD CONSTRAINT constr_component_pk PRIMARY KEY (id);


--
-- Name: fed_user_required_action constr_fed_required_action; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.fed_user_required_action
    ADD CONSTRAINT constr_fed_required_action PRIMARY KEY (required_action, user_id);


--
-- Name: fed_user_attribute constr_fed_user_attr_pk; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.fed_user_attribute
    ADD CONSTRAINT constr_fed_user_attr_pk PRIMARY KEY (id);


--
-- Name: fed_user_consent constr_fed_user_consent_pk; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.fed_user_consent
    ADD CONSTRAINT constr_fed_user_consent_pk PRIMARY KEY (id);


--
-- Name: fed_user_credential constr_fed_user_cred_pk; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.fed_user_credential
    ADD CONSTRAINT constr_fed_user_cred_pk PRIMARY KEY (id);


--
-- Name: fed_user_group_membership constr_fed_user_group; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.fed_user_group_membership
    ADD CONSTRAINT constr_fed_user_group PRIMARY KEY (group_id, user_id);


--
-- Name: fed_user_role_mapping constr_fed_user_role; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.fed_user_role_mapping
    ADD CONSTRAINT constr_fed_user_role PRIMARY KEY (role_id, user_id);


--
-- Name: federated_user constr_federated_user; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.federated_user
    ADD CONSTRAINT constr_federated_user PRIMARY KEY (id);


--
-- Name: realm_default_groups constr_realm_default_groups; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.realm_default_groups
    ADD CONSTRAINT constr_realm_default_groups PRIMARY KEY (realm_id, group_id);


--
-- Name: realm_enabled_event_types constr_realm_enabl_event_types; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.realm_enabled_event_types
    ADD CONSTRAINT constr_realm_enabl_event_types PRIMARY KEY (realm_id, value);


--
-- Name: realm_events_listeners constr_realm_events_listeners; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.realm_events_listeners
    ADD CONSTRAINT constr_realm_events_listeners PRIMARY KEY (realm_id, value);


--
-- Name: realm_supported_locales constr_realm_supported_locales; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.realm_supported_locales
    ADD CONSTRAINT constr_realm_supported_locales PRIMARY KEY (realm_id, value);


--
-- Name: identity_provider constraint_2b; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.identity_provider
    ADD CONSTRAINT constraint_2b PRIMARY KEY (internal_id);


--
-- Name: client_attributes constraint_3c; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.client_attributes
    ADD CONSTRAINT constraint_3c PRIMARY KEY (client_id, name);


--
-- Name: event_entity constraint_4; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.event_entity
    ADD CONSTRAINT constraint_4 PRIMARY KEY (id);


--
-- Name: federated_identity constraint_40; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.federated_identity
    ADD CONSTRAINT constraint_40 PRIMARY KEY (identity_provider, user_id);


--
-- Name: realm constraint_4a; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.realm
    ADD CONSTRAINT constraint_4a PRIMARY KEY (id);


--
-- Name: user_federation_provider constraint_5c; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.user_federation_provider
    ADD CONSTRAINT constraint_5c PRIMARY KEY (id);


--
-- Name: client constraint_7; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.client
    ADD CONSTRAINT constraint_7 PRIMARY KEY (id);


--
-- Name: scope_mapping constraint_81; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.scope_mapping
    ADD CONSTRAINT constraint_81 PRIMARY KEY (client_id, role_id);


--
-- Name: client_node_registrations constraint_84; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.client_node_registrations
    ADD CONSTRAINT constraint_84 PRIMARY KEY (client_id, name);


--
-- Name: realm_attribute constraint_9; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.realm_attribute
    ADD CONSTRAINT constraint_9 PRIMARY KEY (name, realm_id);


--
-- Name: realm_required_credential constraint_92; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.realm_required_credential
    ADD CONSTRAINT constraint_92 PRIMARY KEY (realm_id, type);


--
-- Name: keycloak_role constraint_a; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.keycloak_role
    ADD CONSTRAINT constraint_a PRIMARY KEY (id);


--
-- Name: admin_event_entity constraint_admin_event_entity; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.admin_event_entity
    ADD CONSTRAINT constraint_admin_event_entity PRIMARY KEY (id);


--
-- Name: authenticator_config_entry constraint_auth_cfg_pk; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.authenticator_config_entry
    ADD CONSTRAINT constraint_auth_cfg_pk PRIMARY KEY (authenticator_id, name);


--
-- Name: authentication_execution constraint_auth_exec_pk; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.authentication_execution
    ADD CONSTRAINT constraint_auth_exec_pk PRIMARY KEY (id);


--
-- Name: authentication_flow constraint_auth_flow_pk; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.authentication_flow
    ADD CONSTRAINT constraint_auth_flow_pk PRIMARY KEY (id);


--
-- Name: authenticator_config constraint_auth_pk; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.authenticator_config
    ADD CONSTRAINT constraint_auth_pk PRIMARY KEY (id);


--
-- Name: user_role_mapping constraint_c; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.user_role_mapping
    ADD CONSTRAINT constraint_c PRIMARY KEY (role_id, user_id);


--
-- Name: composite_role constraint_composite_role; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.composite_role
    ADD CONSTRAINT constraint_composite_role PRIMARY KEY (composite, child_role);


--
-- Name: identity_provider_config constraint_d; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.identity_provider_config
    ADD CONSTRAINT constraint_d PRIMARY KEY (identity_provider_id, name);


--
-- Name: policy_config constraint_dpc; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.policy_config
    ADD CONSTRAINT constraint_dpc PRIMARY KEY (policy_id, name);


--
-- Name: realm_smtp_config constraint_e; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.realm_smtp_config
    ADD CONSTRAINT constraint_e PRIMARY KEY (realm_id, name);


--
-- Name: credential constraint_f; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.credential
    ADD CONSTRAINT constraint_f PRIMARY KEY (id);


--
-- Name: user_federation_config constraint_f9; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.user_federation_config
    ADD CONSTRAINT constraint_f9 PRIMARY KEY (user_federation_provider_id, name);


--
-- Name: resource_server_perm_ticket constraint_fapmt; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.resource_server_perm_ticket
    ADD CONSTRAINT constraint_fapmt PRIMARY KEY (id);


--
-- Name: resource_server_resource constraint_farsr; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.resource_server_resource
    ADD CONSTRAINT constraint_farsr PRIMARY KEY (id);


--
-- Name: resource_server_policy constraint_farsrp; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.resource_server_policy
    ADD CONSTRAINT constraint_farsrp PRIMARY KEY (id);


--
-- Name: associated_policy constraint_farsrpap; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.associated_policy
    ADD CONSTRAINT constraint_farsrpap PRIMARY KEY (policy_id, associated_policy_id);


--
-- Name: resource_policy constraint_farsrpp; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.resource_policy
    ADD CONSTRAINT constraint_farsrpp PRIMARY KEY (resource_id, policy_id);


--
-- Name: resource_server_scope constraint_farsrs; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.resource_server_scope
    ADD CONSTRAINT constraint_farsrs PRIMARY KEY (id);


--
-- Name: resource_scope constraint_farsrsp; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.resource_scope
    ADD CONSTRAINT constraint_farsrsp PRIMARY KEY (resource_id, scope_id);


--
-- Name: scope_policy constraint_farsrsps; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.scope_policy
    ADD CONSTRAINT constraint_farsrsps PRIMARY KEY (scope_id, policy_id);


--
-- Name: user_entity constraint_fb; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.user_entity
    ADD CONSTRAINT constraint_fb PRIMARY KEY (id);


--
-- Name: user_federation_mapper_config constraint_fedmapper_cfg_pm; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.user_federation_mapper_config
    ADD CONSTRAINT constraint_fedmapper_cfg_pm PRIMARY KEY (user_federation_mapper_id, name);


--
-- Name: user_federation_mapper constraint_fedmapperpm; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.user_federation_mapper
    ADD CONSTRAINT constraint_fedmapperpm PRIMARY KEY (id);


--
-- Name: fed_user_consent_cl_scope constraint_fgrntcsnt_clsc_pm; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.fed_user_consent_cl_scope
    ADD CONSTRAINT constraint_fgrntcsnt_clsc_pm PRIMARY KEY (user_consent_id, scope_id);


--
-- Name: user_consent_client_scope constraint_grntcsnt_clsc_pm; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.user_consent_client_scope
    ADD CONSTRAINT constraint_grntcsnt_clsc_pm PRIMARY KEY (user_consent_id, scope_id);


--
-- Name: user_consent constraint_grntcsnt_pm; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.user_consent
    ADD CONSTRAINT constraint_grntcsnt_pm PRIMARY KEY (id);


--
-- Name: keycloak_group constraint_group; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.keycloak_group
    ADD CONSTRAINT constraint_group PRIMARY KEY (id);


--
-- Name: group_attribute constraint_group_attribute_pk; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.group_attribute
    ADD CONSTRAINT constraint_group_attribute_pk PRIMARY KEY (id);


--
-- Name: group_role_mapping constraint_group_role; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.group_role_mapping
    ADD CONSTRAINT constraint_group_role PRIMARY KEY (role_id, group_id);


--
-- Name: identity_provider_mapper constraint_idpm; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.identity_provider_mapper
    ADD CONSTRAINT constraint_idpm PRIMARY KEY (id);


--
-- Name: idp_mapper_config constraint_idpmconfig; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.idp_mapper_config
    ADD CONSTRAINT constraint_idpmconfig PRIMARY KEY (idp_mapper_id, name);


--
-- Name: jgroups_ping constraint_jgroups_ping; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.jgroups_ping
    ADD CONSTRAINT constraint_jgroups_ping PRIMARY KEY (address);


--
-- Name: migration_model constraint_migmod; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.migration_model
    ADD CONSTRAINT constraint_migmod PRIMARY KEY (id);


--
-- Name: offline_client_session constraint_offl_cl_ses_pk3; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.offline_client_session
    ADD CONSTRAINT constraint_offl_cl_ses_pk3 PRIMARY KEY (user_session_id, client_id, client_storage_provider, external_client_id, offline_flag);


--
-- Name: offline_user_session constraint_offl_us_ses_pk2; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.offline_user_session
    ADD CONSTRAINT constraint_offl_us_ses_pk2 PRIMARY KEY (user_session_id, offline_flag);


--
-- Name: protocol_mapper constraint_pcm; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.protocol_mapper
    ADD CONSTRAINT constraint_pcm PRIMARY KEY (id);


--
-- Name: protocol_mapper_config constraint_pmconfig; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.protocol_mapper_config
    ADD CONSTRAINT constraint_pmconfig PRIMARY KEY (protocol_mapper_id, name);


--
-- Name: redirect_uris constraint_redirect_uris; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.redirect_uris
    ADD CONSTRAINT constraint_redirect_uris PRIMARY KEY (client_id, value);


--
-- Name: required_action_config constraint_req_act_cfg_pk; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.required_action_config
    ADD CONSTRAINT constraint_req_act_cfg_pk PRIMARY KEY (required_action_id, name);


--
-- Name: required_action_provider constraint_req_act_prv_pk; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.required_action_provider
    ADD CONSTRAINT constraint_req_act_prv_pk PRIMARY KEY (id);


--
-- Name: user_required_action constraint_required_action; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.user_required_action
    ADD CONSTRAINT constraint_required_action PRIMARY KEY (required_action, user_id);


--
-- Name: resource_uris constraint_resour_uris_pk; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.resource_uris
    ADD CONSTRAINT constraint_resour_uris_pk PRIMARY KEY (resource_id, value);


--
-- Name: role_attribute constraint_role_attribute_pk; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.role_attribute
    ADD CONSTRAINT constraint_role_attribute_pk PRIMARY KEY (id);


--
-- Name: revoked_token constraint_rt; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.revoked_token
    ADD CONSTRAINT constraint_rt PRIMARY KEY (id);


--
-- Name: user_attribute constraint_user_attribute_pk; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.user_attribute
    ADD CONSTRAINT constraint_user_attribute_pk PRIMARY KEY (id);


--
-- Name: user_group_membership constraint_user_group; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.user_group_membership
    ADD CONSTRAINT constraint_user_group PRIMARY KEY (group_id, user_id);


--
-- Name: web_origins constraint_web_origins; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.web_origins
    ADD CONSTRAINT constraint_web_origins PRIMARY KEY (client_id, value);


--
-- Name: databasechangeloglock databasechangeloglock_pkey; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.databasechangeloglock
    ADD CONSTRAINT databasechangeloglock_pkey PRIMARY KEY (id);


--
-- Name: client_scope_attributes pk_cl_tmpl_attr; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.client_scope_attributes
    ADD CONSTRAINT pk_cl_tmpl_attr PRIMARY KEY (scope_id, name);


--
-- Name: client_scope pk_cli_template; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.client_scope
    ADD CONSTRAINT pk_cli_template PRIMARY KEY (id);


--
-- Name: resource_server pk_resource_server; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.resource_server
    ADD CONSTRAINT pk_resource_server PRIMARY KEY (id);


--
-- Name: client_scope_role_mapping pk_template_scope; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.client_scope_role_mapping
    ADD CONSTRAINT pk_template_scope PRIMARY KEY (scope_id, role_id);


--
-- Name: workflow_state pk_workflow_state; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.workflow_state
    ADD CONSTRAINT pk_workflow_state PRIMARY KEY (execution_id);


--
-- Name: default_client_scope r_def_cli_scope_bind; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.default_client_scope
    ADD CONSTRAINT r_def_cli_scope_bind PRIMARY KEY (realm_id, scope_id);


--
-- Name: realm_localizations realm_localizations_pkey; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.realm_localizations
    ADD CONSTRAINT realm_localizations_pkey PRIMARY KEY (realm_id, locale);


--
-- Name: resource_attribute res_attr_pk; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.resource_attribute
    ADD CONSTRAINT res_attr_pk PRIMARY KEY (id);


--
-- Name: keycloak_group sibling_names; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.keycloak_group
    ADD CONSTRAINT sibling_names UNIQUE (realm_id, parent_group, name);


--
-- Name: identity_provider uk_2daelwnibji49avxsrtuf6xj33; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.identity_provider
    ADD CONSTRAINT uk_2daelwnibji49avxsrtuf6xj33 UNIQUE (provider_alias, realm_id);


--
-- Name: client uk_b71cjlbenv945rb6gcon438at; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.client
    ADD CONSTRAINT uk_b71cjlbenv945rb6gcon438at UNIQUE (realm_id, client_id);


--
-- Name: client_scope uk_cli_scope; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.client_scope
    ADD CONSTRAINT uk_cli_scope UNIQUE (realm_id, name);


--
-- Name: user_entity uk_dykn684sl8up1crfei6eckhd7; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.user_entity
    ADD CONSTRAINT uk_dykn684sl8up1crfei6eckhd7 UNIQUE (realm_id, email_constraint);


--
-- Name: user_consent uk_external_consent; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.user_consent
    ADD CONSTRAINT uk_external_consent UNIQUE (client_storage_provider, external_client_id, user_id);


--
-- Name: resource_server_resource uk_frsr6t700s9v50bu18ws5ha6; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.resource_server_resource
    ADD CONSTRAINT uk_frsr6t700s9v50bu18ws5ha6 UNIQUE (name, owner, resource_server_id);


--
-- Name: resource_server_perm_ticket uk_frsr6t700s9v50bu18ws5pmt; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.resource_server_perm_ticket
    ADD CONSTRAINT uk_frsr6t700s9v50bu18ws5pmt UNIQUE (owner, requester, resource_server_id, resource_id, scope_id);


--
-- Name: resource_server_policy uk_frsrpt700s9v50bu18ws5ha6; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.resource_server_policy
    ADD CONSTRAINT uk_frsrpt700s9v50bu18ws5ha6 UNIQUE (name, resource_server_id);


--
-- Name: resource_server_scope uk_frsrst700s9v50bu18ws5ha6; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.resource_server_scope
    ADD CONSTRAINT uk_frsrst700s9v50bu18ws5ha6 UNIQUE (name, resource_server_id);


--
-- Name: user_consent uk_local_consent; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.user_consent
    ADD CONSTRAINT uk_local_consent UNIQUE (client_id, user_id);


--
-- Name: migration_model uk_migration_update_time; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.migration_model
    ADD CONSTRAINT uk_migration_update_time UNIQUE (update_time);


--
-- Name: migration_model uk_migration_version; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.migration_model
    ADD CONSTRAINT uk_migration_version UNIQUE (version);


--
-- Name: org uk_org_alias; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.org
    ADD CONSTRAINT uk_org_alias UNIQUE (realm_id, alias);


--
-- Name: org uk_org_group; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.org
    ADD CONSTRAINT uk_org_group UNIQUE (group_id);


--
-- Name: org uk_org_name; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.org
    ADD CONSTRAINT uk_org_name UNIQUE (realm_id, name);


--
-- Name: realm uk_orvsdmla56612eaefiq6wl5oi; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.realm
    ADD CONSTRAINT uk_orvsdmla56612eaefiq6wl5oi UNIQUE (name);


--
-- Name: user_entity uk_ru8tt6t700s9v50bu18ws5ha6; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.user_entity
    ADD CONSTRAINT uk_ru8tt6t700s9v50bu18ws5ha6 UNIQUE (realm_id, username);


--
-- Name: workflow_state uq_workflow_resource; Type: CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.workflow_state
    ADD CONSTRAINT uq_workflow_resource UNIQUE (workflow_id, resource_id);


--
-- Name: fed_user_attr_long_values; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX fed_user_attr_long_values ON public.fed_user_attribute USING btree (long_value_hash, name);


--
-- Name: fed_user_attr_long_values_lower_case; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX fed_user_attr_long_values_lower_case ON public.fed_user_attribute USING btree (long_value_hash_lower_case, name);


--
-- Name: idx_admin_event_time; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_admin_event_time ON public.admin_event_entity USING btree (realm_id, admin_event_time);


--
-- Name: idx_assoc_pol_assoc_pol_id; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_assoc_pol_assoc_pol_id ON public.associated_policy USING btree (associated_policy_id);


--
-- Name: idx_auth_config_realm; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_auth_config_realm ON public.authenticator_config USING btree (realm_id);


--
-- Name: idx_auth_exec_flow; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_auth_exec_flow ON public.authentication_execution USING btree (flow_id);


--
-- Name: idx_auth_exec_realm_flow; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_auth_exec_realm_flow ON public.authentication_execution USING btree (realm_id, flow_id);


--
-- Name: idx_auth_flow_realm; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_auth_flow_realm ON public.authentication_flow USING btree (realm_id);


--
-- Name: idx_cl_clscope; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_cl_clscope ON public.client_scope_client USING btree (scope_id);


--
-- Name: idx_client_att_by_name_value; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_client_att_by_name_value ON public.client_attributes USING btree (name, substr(value, 1, 255));


--
-- Name: idx_client_id; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_client_id ON public.client USING btree (client_id);


--
-- Name: idx_client_init_acc_realm; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_client_init_acc_realm ON public.client_initial_access USING btree (realm_id);


--
-- Name: idx_clscope_attrs; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_clscope_attrs ON public.client_scope_attributes USING btree (scope_id);


--
-- Name: idx_clscope_cl; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_clscope_cl ON public.client_scope_client USING btree (client_id);


--
-- Name: idx_clscope_protmap; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_clscope_protmap ON public.protocol_mapper USING btree (client_scope_id);


--
-- Name: idx_clscope_role; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_clscope_role ON public.client_scope_role_mapping USING btree (scope_id);


--
-- Name: idx_compo_config_compo; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_compo_config_compo ON public.component_config USING btree (component_id);


--
-- Name: idx_component_provider_type; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_component_provider_type ON public.component USING btree (provider_type);


--
-- Name: idx_component_realm; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_component_realm ON public.component USING btree (realm_id);


--
-- Name: idx_composite; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_composite ON public.composite_role USING btree (composite);


--
-- Name: idx_composite_child; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_composite_child ON public.composite_role USING btree (child_role);


--
-- Name: idx_defcls_realm; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_defcls_realm ON public.default_client_scope USING btree (realm_id);


--
-- Name: idx_defcls_scope; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_defcls_scope ON public.default_client_scope USING btree (scope_id);


--
-- Name: idx_event_entity_user_id_type; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_event_entity_user_id_type ON public.event_entity USING btree (user_id, type, event_time);


--
-- Name: idx_event_time; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_event_time ON public.event_entity USING btree (realm_id, event_time);


--
-- Name: idx_fedidentity_feduser; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_fedidentity_feduser ON public.federated_identity USING btree (federated_user_id);


--
-- Name: idx_fedidentity_user; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_fedidentity_user ON public.federated_identity USING btree (user_id);


--
-- Name: idx_fu_attribute; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_fu_attribute ON public.fed_user_attribute USING btree (user_id, realm_id, name);


--
-- Name: idx_fu_cnsnt_ext; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_fu_cnsnt_ext ON public.fed_user_consent USING btree (user_id, client_storage_provider, external_client_id);


--
-- Name: idx_fu_consent; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_fu_consent ON public.fed_user_consent USING btree (user_id, client_id);


--
-- Name: idx_fu_consent_ru; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_fu_consent_ru ON public.fed_user_consent USING btree (realm_id, user_id);


--
-- Name: idx_fu_credential; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_fu_credential ON public.fed_user_credential USING btree (user_id, type);


--
-- Name: idx_fu_credential_ru; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_fu_credential_ru ON public.fed_user_credential USING btree (realm_id, user_id);


--
-- Name: idx_fu_group_membership; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_fu_group_membership ON public.fed_user_group_membership USING btree (user_id, group_id);


--
-- Name: idx_fu_group_membership_ru; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_fu_group_membership_ru ON public.fed_user_group_membership USING btree (realm_id, user_id);


--
-- Name: idx_fu_required_action; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_fu_required_action ON public.fed_user_required_action USING btree (user_id, required_action);


--
-- Name: idx_fu_required_action_ru; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_fu_required_action_ru ON public.fed_user_required_action USING btree (realm_id, user_id);


--
-- Name: idx_fu_role_mapping; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_fu_role_mapping ON public.fed_user_role_mapping USING btree (user_id, role_id);


--
-- Name: idx_fu_role_mapping_ru; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_fu_role_mapping_ru ON public.fed_user_role_mapping USING btree (realm_id, user_id);


--
-- Name: idx_group_att_by_name_value; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_group_att_by_name_value ON public.group_attribute USING btree (name, ((value)::character varying(250)));


--
-- Name: idx_group_attr_group; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_group_attr_group ON public.group_attribute USING btree (group_id);


--
-- Name: idx_group_role_mapp_group; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_group_role_mapp_group ON public.group_role_mapping USING btree (group_id);


--
-- Name: idx_id_prov_mapp_realm; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_id_prov_mapp_realm ON public.identity_provider_mapper USING btree (realm_id);


--
-- Name: idx_ident_prov_realm; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_ident_prov_realm ON public.identity_provider USING btree (realm_id);


--
-- Name: idx_idp_for_login; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_idp_for_login ON public.identity_provider USING btree (realm_id, enabled, link_only, hide_on_login, organization_id);


--
-- Name: idx_idp_realm_org; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_idp_realm_org ON public.identity_provider USING btree (realm_id, organization_id);


--
-- Name: idx_keycloak_role_client; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_keycloak_role_client ON public.keycloak_role USING btree (client);


--
-- Name: idx_keycloak_role_realm; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_keycloak_role_realm ON public.keycloak_role USING btree (realm);


--
-- Name: idx_offline_css_by_client; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_offline_css_by_client ON public.offline_client_session USING btree (client_id, offline_flag) WHERE ((client_id)::text <> 'external'::text);


--
-- Name: idx_offline_css_by_client_storage_provider; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_offline_css_by_client_storage_provider ON public.offline_client_session USING btree (client_storage_provider, external_client_id, offline_flag) WHERE ((client_storage_provider)::text <> 'internal'::text);


--
-- Name: idx_offline_uss_by_broker_session_id; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_offline_uss_by_broker_session_id ON public.offline_user_session USING btree (broker_session_id, realm_id);


--
-- Name: idx_offline_uss_by_last_session_refresh; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_offline_uss_by_last_session_refresh ON public.offline_user_session USING btree (realm_id, offline_flag, last_session_refresh);


--
-- Name: idx_offline_uss_by_user; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_offline_uss_by_user ON public.offline_user_session USING btree (user_id, realm_id, offline_flag);


--
-- Name: idx_org_domain_org_id; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_org_domain_org_id ON public.org_domain USING btree (org_id);


--
-- Name: idx_perm_ticket_owner; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_perm_ticket_owner ON public.resource_server_perm_ticket USING btree (owner);


--
-- Name: idx_perm_ticket_requester; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_perm_ticket_requester ON public.resource_server_perm_ticket USING btree (requester);


--
-- Name: idx_protocol_mapper_client; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_protocol_mapper_client ON public.protocol_mapper USING btree (client_id);


--
-- Name: idx_realm_attr_realm; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_realm_attr_realm ON public.realm_attribute USING btree (realm_id);


--
-- Name: idx_realm_clscope; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_realm_clscope ON public.client_scope USING btree (realm_id);


--
-- Name: idx_realm_def_grp_realm; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_realm_def_grp_realm ON public.realm_default_groups USING btree (realm_id);


--
-- Name: idx_realm_evt_list_realm; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_realm_evt_list_realm ON public.realm_events_listeners USING btree (realm_id);


--
-- Name: idx_realm_evt_types_realm; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_realm_evt_types_realm ON public.realm_enabled_event_types USING btree (realm_id);


--
-- Name: idx_realm_master_adm_cli; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_realm_master_adm_cli ON public.realm USING btree (master_admin_client);


--
-- Name: idx_realm_supp_local_realm; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_realm_supp_local_realm ON public.realm_supported_locales USING btree (realm_id);


--
-- Name: idx_redir_uri_client; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_redir_uri_client ON public.redirect_uris USING btree (client_id);


--
-- Name: idx_req_act_prov_realm; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_req_act_prov_realm ON public.required_action_provider USING btree (realm_id);


--
-- Name: idx_res_policy_policy; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_res_policy_policy ON public.resource_policy USING btree (policy_id);


--
-- Name: idx_res_scope_scope; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_res_scope_scope ON public.resource_scope USING btree (scope_id);


--
-- Name: idx_res_serv_pol_res_serv; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_res_serv_pol_res_serv ON public.resource_server_policy USING btree (resource_server_id);


--
-- Name: idx_res_srv_res_res_srv; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_res_srv_res_res_srv ON public.resource_server_resource USING btree (resource_server_id);


--
-- Name: idx_res_srv_scope_res_srv; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_res_srv_scope_res_srv ON public.resource_server_scope USING btree (resource_server_id);


--
-- Name: idx_rev_token_on_expire; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_rev_token_on_expire ON public.revoked_token USING btree (expire);


--
-- Name: idx_role_attribute; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_role_attribute ON public.role_attribute USING btree (role_id);


--
-- Name: idx_role_clscope; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_role_clscope ON public.client_scope_role_mapping USING btree (role_id);


--
-- Name: idx_scope_mapping_role; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_scope_mapping_role ON public.scope_mapping USING btree (role_id);


--
-- Name: idx_scope_policy_policy; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_scope_policy_policy ON public.scope_policy USING btree (policy_id);


--
-- Name: idx_update_time; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_update_time ON public.migration_model USING btree (update_time);


--
-- Name: idx_usconsent_clscope; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_usconsent_clscope ON public.user_consent_client_scope USING btree (user_consent_id);


--
-- Name: idx_usconsent_scope_id; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_usconsent_scope_id ON public.user_consent_client_scope USING btree (scope_id);


--
-- Name: idx_user_attribute; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_user_attribute ON public.user_attribute USING btree (user_id);


--
-- Name: idx_user_attribute_name; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_user_attribute_name ON public.user_attribute USING btree (name, value);


--
-- Name: idx_user_consent; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_user_consent ON public.user_consent USING btree (user_id);


--
-- Name: idx_user_credential; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_user_credential ON public.credential USING btree (user_id);


--
-- Name: idx_user_email; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_user_email ON public.user_entity USING btree (email);


--
-- Name: idx_user_group_mapping; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_user_group_mapping ON public.user_group_membership USING btree (user_id);


--
-- Name: idx_user_reqactions; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_user_reqactions ON public.user_required_action USING btree (user_id);


--
-- Name: idx_user_role_mapping; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_user_role_mapping ON public.user_role_mapping USING btree (user_id);


--
-- Name: idx_user_service_account; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_user_service_account ON public.user_entity USING btree (realm_id, service_account_client_link);


--
-- Name: idx_usr_fed_map_fed_prv; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_usr_fed_map_fed_prv ON public.user_federation_mapper USING btree (federation_provider_id);


--
-- Name: idx_usr_fed_map_realm; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_usr_fed_map_realm ON public.user_federation_mapper USING btree (realm_id);


--
-- Name: idx_usr_fed_prv_realm; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_usr_fed_prv_realm ON public.user_federation_provider USING btree (realm_id);


--
-- Name: idx_web_orig_client; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_web_orig_client ON public.web_origins USING btree (client_id);


--
-- Name: idx_workflow_state_provider; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_workflow_state_provider ON public.workflow_state USING btree (resource_id, workflow_provider_id);


--
-- Name: idx_workflow_state_step; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX idx_workflow_state_step ON public.workflow_state USING btree (workflow_id, scheduled_step_id);


--
-- Name: user_attr_long_values; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX user_attr_long_values ON public.user_attribute USING btree (long_value_hash, name);


--
-- Name: user_attr_long_values_lower_case; Type: INDEX; Schema: public; Owner: keycloak
--

CREATE INDEX user_attr_long_values_lower_case ON public.user_attribute USING btree (long_value_hash_lower_case, name);


--
-- Name: identity_provider fk2b4ebc52ae5c3b34; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.identity_provider
    ADD CONSTRAINT fk2b4ebc52ae5c3b34 FOREIGN KEY (realm_id) REFERENCES public.realm(id);


--
-- Name: client_attributes fk3c47c64beacca966; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.client_attributes
    ADD CONSTRAINT fk3c47c64beacca966 FOREIGN KEY (client_id) REFERENCES public.client(id);


--
-- Name: federated_identity fk404288b92ef007a6; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.federated_identity
    ADD CONSTRAINT fk404288b92ef007a6 FOREIGN KEY (user_id) REFERENCES public.user_entity(id);


--
-- Name: client_node_registrations fk4129723ba992f594; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.client_node_registrations
    ADD CONSTRAINT fk4129723ba992f594 FOREIGN KEY (client_id) REFERENCES public.client(id);


--
-- Name: redirect_uris fk_1burs8pb4ouj97h5wuppahv9f; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.redirect_uris
    ADD CONSTRAINT fk_1burs8pb4ouj97h5wuppahv9f FOREIGN KEY (client_id) REFERENCES public.client(id);


--
-- Name: user_federation_provider fk_1fj32f6ptolw2qy60cd8n01e8; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.user_federation_provider
    ADD CONSTRAINT fk_1fj32f6ptolw2qy60cd8n01e8 FOREIGN KEY (realm_id) REFERENCES public.realm(id);


--
-- Name: realm_required_credential fk_5hg65lybevavkqfki3kponh9v; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.realm_required_credential
    ADD CONSTRAINT fk_5hg65lybevavkqfki3kponh9v FOREIGN KEY (realm_id) REFERENCES public.realm(id);


--
-- Name: resource_attribute fk_5hrm2vlf9ql5fu022kqepovbr; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.resource_attribute
    ADD CONSTRAINT fk_5hrm2vlf9ql5fu022kqepovbr FOREIGN KEY (resource_id) REFERENCES public.resource_server_resource(id);


--
-- Name: user_attribute fk_5hrm2vlf9ql5fu043kqepovbr; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.user_attribute
    ADD CONSTRAINT fk_5hrm2vlf9ql5fu043kqepovbr FOREIGN KEY (user_id) REFERENCES public.user_entity(id);


--
-- Name: user_required_action fk_6qj3w1jw9cvafhe19bwsiuvmd; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.user_required_action
    ADD CONSTRAINT fk_6qj3w1jw9cvafhe19bwsiuvmd FOREIGN KEY (user_id) REFERENCES public.user_entity(id);


--
-- Name: keycloak_role fk_6vyqfe4cn4wlq8r6kt5vdsj5c; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.keycloak_role
    ADD CONSTRAINT fk_6vyqfe4cn4wlq8r6kt5vdsj5c FOREIGN KEY (realm) REFERENCES public.realm(id);


--
-- Name: realm_smtp_config fk_70ej8xdxgxd0b9hh6180irr0o; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.realm_smtp_config
    ADD CONSTRAINT fk_70ej8xdxgxd0b9hh6180irr0o FOREIGN KEY (realm_id) REFERENCES public.realm(id);


--
-- Name: realm_attribute fk_8shxd6l3e9atqukacxgpffptw; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.realm_attribute
    ADD CONSTRAINT fk_8shxd6l3e9atqukacxgpffptw FOREIGN KEY (realm_id) REFERENCES public.realm(id);


--
-- Name: composite_role fk_a63wvekftu8jo1pnj81e7mce2; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.composite_role
    ADD CONSTRAINT fk_a63wvekftu8jo1pnj81e7mce2 FOREIGN KEY (composite) REFERENCES public.keycloak_role(id);


--
-- Name: authentication_execution fk_auth_exec_flow; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.authentication_execution
    ADD CONSTRAINT fk_auth_exec_flow FOREIGN KEY (flow_id) REFERENCES public.authentication_flow(id);


--
-- Name: authentication_execution fk_auth_exec_realm; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.authentication_execution
    ADD CONSTRAINT fk_auth_exec_realm FOREIGN KEY (realm_id) REFERENCES public.realm(id);


--
-- Name: authentication_flow fk_auth_flow_realm; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.authentication_flow
    ADD CONSTRAINT fk_auth_flow_realm FOREIGN KEY (realm_id) REFERENCES public.realm(id);


--
-- Name: authenticator_config fk_auth_realm; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.authenticator_config
    ADD CONSTRAINT fk_auth_realm FOREIGN KEY (realm_id) REFERENCES public.realm(id);


--
-- Name: user_role_mapping fk_c4fqv34p1mbylloxang7b1q3l; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.user_role_mapping
    ADD CONSTRAINT fk_c4fqv34p1mbylloxang7b1q3l FOREIGN KEY (user_id) REFERENCES public.user_entity(id);


--
-- Name: client_scope_attributes fk_cl_scope_attr_scope; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.client_scope_attributes
    ADD CONSTRAINT fk_cl_scope_attr_scope FOREIGN KEY (scope_id) REFERENCES public.client_scope(id);


--
-- Name: client_scope_role_mapping fk_cl_scope_rm_scope; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.client_scope_role_mapping
    ADD CONSTRAINT fk_cl_scope_rm_scope FOREIGN KEY (scope_id) REFERENCES public.client_scope(id);


--
-- Name: protocol_mapper fk_cli_scope_mapper; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.protocol_mapper
    ADD CONSTRAINT fk_cli_scope_mapper FOREIGN KEY (client_scope_id) REFERENCES public.client_scope(id);


--
-- Name: client_initial_access fk_client_init_acc_realm; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.client_initial_access
    ADD CONSTRAINT fk_client_init_acc_realm FOREIGN KEY (realm_id) REFERENCES public.realm(id);


--
-- Name: component_config fk_component_config; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.component_config
    ADD CONSTRAINT fk_component_config FOREIGN KEY (component_id) REFERENCES public.component(id);


--
-- Name: component fk_component_realm; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.component
    ADD CONSTRAINT fk_component_realm FOREIGN KEY (realm_id) REFERENCES public.realm(id);


--
-- Name: realm_default_groups fk_def_groups_realm; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.realm_default_groups
    ADD CONSTRAINT fk_def_groups_realm FOREIGN KEY (realm_id) REFERENCES public.realm(id);


--
-- Name: user_federation_mapper_config fk_fedmapper_cfg; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.user_federation_mapper_config
    ADD CONSTRAINT fk_fedmapper_cfg FOREIGN KEY (user_federation_mapper_id) REFERENCES public.user_federation_mapper(id);


--
-- Name: user_federation_mapper fk_fedmapperpm_fedprv; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.user_federation_mapper
    ADD CONSTRAINT fk_fedmapperpm_fedprv FOREIGN KEY (federation_provider_id) REFERENCES public.user_federation_provider(id);


--
-- Name: user_federation_mapper fk_fedmapperpm_realm; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.user_federation_mapper
    ADD CONSTRAINT fk_fedmapperpm_realm FOREIGN KEY (realm_id) REFERENCES public.realm(id);


--
-- Name: associated_policy fk_frsr5s213xcx4wnkog82ssrfy; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.associated_policy
    ADD CONSTRAINT fk_frsr5s213xcx4wnkog82ssrfy FOREIGN KEY (associated_policy_id) REFERENCES public.resource_server_policy(id);


--
-- Name: scope_policy fk_frsrasp13xcx4wnkog82ssrfy; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.scope_policy
    ADD CONSTRAINT fk_frsrasp13xcx4wnkog82ssrfy FOREIGN KEY (policy_id) REFERENCES public.resource_server_policy(id);


--
-- Name: resource_server_perm_ticket fk_frsrho213xcx4wnkog82sspmt; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.resource_server_perm_ticket
    ADD CONSTRAINT fk_frsrho213xcx4wnkog82sspmt FOREIGN KEY (resource_server_id) REFERENCES public.resource_server(id);


--
-- Name: resource_server_resource fk_frsrho213xcx4wnkog82ssrfy; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.resource_server_resource
    ADD CONSTRAINT fk_frsrho213xcx4wnkog82ssrfy FOREIGN KEY (resource_server_id) REFERENCES public.resource_server(id);


--
-- Name: resource_server_perm_ticket fk_frsrho213xcx4wnkog83sspmt; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.resource_server_perm_ticket
    ADD CONSTRAINT fk_frsrho213xcx4wnkog83sspmt FOREIGN KEY (resource_id) REFERENCES public.resource_server_resource(id);


--
-- Name: resource_server_perm_ticket fk_frsrho213xcx4wnkog84sspmt; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.resource_server_perm_ticket
    ADD CONSTRAINT fk_frsrho213xcx4wnkog84sspmt FOREIGN KEY (scope_id) REFERENCES public.resource_server_scope(id);


--
-- Name: associated_policy fk_frsrpas14xcx4wnkog82ssrfy; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.associated_policy
    ADD CONSTRAINT fk_frsrpas14xcx4wnkog82ssrfy FOREIGN KEY (policy_id) REFERENCES public.resource_server_policy(id);


--
-- Name: scope_policy fk_frsrpass3xcx4wnkog82ssrfy; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.scope_policy
    ADD CONSTRAINT fk_frsrpass3xcx4wnkog82ssrfy FOREIGN KEY (scope_id) REFERENCES public.resource_server_scope(id);


--
-- Name: resource_server_perm_ticket fk_frsrpo2128cx4wnkog82ssrfy; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.resource_server_perm_ticket
    ADD CONSTRAINT fk_frsrpo2128cx4wnkog82ssrfy FOREIGN KEY (policy_id) REFERENCES public.resource_server_policy(id);


--
-- Name: resource_server_policy fk_frsrpo213xcx4wnkog82ssrfy; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.resource_server_policy
    ADD CONSTRAINT fk_frsrpo213xcx4wnkog82ssrfy FOREIGN KEY (resource_server_id) REFERENCES public.resource_server(id);


--
-- Name: resource_scope fk_frsrpos13xcx4wnkog82ssrfy; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.resource_scope
    ADD CONSTRAINT fk_frsrpos13xcx4wnkog82ssrfy FOREIGN KEY (resource_id) REFERENCES public.resource_server_resource(id);


--
-- Name: resource_policy fk_frsrpos53xcx4wnkog82ssrfy; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.resource_policy
    ADD CONSTRAINT fk_frsrpos53xcx4wnkog82ssrfy FOREIGN KEY (resource_id) REFERENCES public.resource_server_resource(id);


--
-- Name: resource_policy fk_frsrpp213xcx4wnkog82ssrfy; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.resource_policy
    ADD CONSTRAINT fk_frsrpp213xcx4wnkog82ssrfy FOREIGN KEY (policy_id) REFERENCES public.resource_server_policy(id);


--
-- Name: resource_scope fk_frsrps213xcx4wnkog82ssrfy; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.resource_scope
    ADD CONSTRAINT fk_frsrps213xcx4wnkog82ssrfy FOREIGN KEY (scope_id) REFERENCES public.resource_server_scope(id);


--
-- Name: resource_server_scope fk_frsrso213xcx4wnkog82ssrfy; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.resource_server_scope
    ADD CONSTRAINT fk_frsrso213xcx4wnkog82ssrfy FOREIGN KEY (resource_server_id) REFERENCES public.resource_server(id);


--
-- Name: composite_role fk_gr7thllb9lu8q4vqa4524jjy8; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.composite_role
    ADD CONSTRAINT fk_gr7thllb9lu8q4vqa4524jjy8 FOREIGN KEY (child_role) REFERENCES public.keycloak_role(id);


--
-- Name: user_consent_client_scope fk_grntcsnt_clsc_usc; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.user_consent_client_scope
    ADD CONSTRAINT fk_grntcsnt_clsc_usc FOREIGN KEY (user_consent_id) REFERENCES public.user_consent(id);


--
-- Name: user_consent fk_grntcsnt_user; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.user_consent
    ADD CONSTRAINT fk_grntcsnt_user FOREIGN KEY (user_id) REFERENCES public.user_entity(id);


--
-- Name: group_attribute fk_group_attribute_group; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.group_attribute
    ADD CONSTRAINT fk_group_attribute_group FOREIGN KEY (group_id) REFERENCES public.keycloak_group(id);


--
-- Name: group_role_mapping fk_group_role_group; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.group_role_mapping
    ADD CONSTRAINT fk_group_role_group FOREIGN KEY (group_id) REFERENCES public.keycloak_group(id);


--
-- Name: realm_enabled_event_types fk_h846o4h0w8epx5nwedrf5y69j; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.realm_enabled_event_types
    ADD CONSTRAINT fk_h846o4h0w8epx5nwedrf5y69j FOREIGN KEY (realm_id) REFERENCES public.realm(id);


--
-- Name: realm_events_listeners fk_h846o4h0w8epx5nxev9f5y69j; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.realm_events_listeners
    ADD CONSTRAINT fk_h846o4h0w8epx5nxev9f5y69j FOREIGN KEY (realm_id) REFERENCES public.realm(id);


--
-- Name: identity_provider_mapper fk_idpm_realm; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.identity_provider_mapper
    ADD CONSTRAINT fk_idpm_realm FOREIGN KEY (realm_id) REFERENCES public.realm(id);


--
-- Name: idp_mapper_config fk_idpmconfig; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.idp_mapper_config
    ADD CONSTRAINT fk_idpmconfig FOREIGN KEY (idp_mapper_id) REFERENCES public.identity_provider_mapper(id);


--
-- Name: web_origins fk_lojpho213xcx4wnkog82ssrfy; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.web_origins
    ADD CONSTRAINT fk_lojpho213xcx4wnkog82ssrfy FOREIGN KEY (client_id) REFERENCES public.client(id);


--
-- Name: scope_mapping fk_ouse064plmlr732lxjcn1q5f1; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.scope_mapping
    ADD CONSTRAINT fk_ouse064plmlr732lxjcn1q5f1 FOREIGN KEY (client_id) REFERENCES public.client(id);


--
-- Name: protocol_mapper fk_pcm_realm; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.protocol_mapper
    ADD CONSTRAINT fk_pcm_realm FOREIGN KEY (client_id) REFERENCES public.client(id);


--
-- Name: credential fk_pfyr0glasqyl0dei3kl69r6v0; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.credential
    ADD CONSTRAINT fk_pfyr0glasqyl0dei3kl69r6v0 FOREIGN KEY (user_id) REFERENCES public.user_entity(id);


--
-- Name: protocol_mapper_config fk_pmconfig; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.protocol_mapper_config
    ADD CONSTRAINT fk_pmconfig FOREIGN KEY (protocol_mapper_id) REFERENCES public.protocol_mapper(id);


--
-- Name: default_client_scope fk_r_def_cli_scope_realm; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.default_client_scope
    ADD CONSTRAINT fk_r_def_cli_scope_realm FOREIGN KEY (realm_id) REFERENCES public.realm(id);


--
-- Name: required_action_provider fk_req_act_realm; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.required_action_provider
    ADD CONSTRAINT fk_req_act_realm FOREIGN KEY (realm_id) REFERENCES public.realm(id);


--
-- Name: resource_uris fk_resource_server_uris; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.resource_uris
    ADD CONSTRAINT fk_resource_server_uris FOREIGN KEY (resource_id) REFERENCES public.resource_server_resource(id);


--
-- Name: role_attribute fk_role_attribute_id; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.role_attribute
    ADD CONSTRAINT fk_role_attribute_id FOREIGN KEY (role_id) REFERENCES public.keycloak_role(id);


--
-- Name: realm_supported_locales fk_supported_locales_realm; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.realm_supported_locales
    ADD CONSTRAINT fk_supported_locales_realm FOREIGN KEY (realm_id) REFERENCES public.realm(id);


--
-- Name: user_federation_config fk_t13hpu1j94r2ebpekr39x5eu5; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.user_federation_config
    ADD CONSTRAINT fk_t13hpu1j94r2ebpekr39x5eu5 FOREIGN KEY (user_federation_provider_id) REFERENCES public.user_federation_provider(id);


--
-- Name: user_group_membership fk_user_group_user; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.user_group_membership
    ADD CONSTRAINT fk_user_group_user FOREIGN KEY (user_id) REFERENCES public.user_entity(id);


--
-- Name: policy_config fkdc34197cf864c4e43; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.policy_config
    ADD CONSTRAINT fkdc34197cf864c4e43 FOREIGN KEY (policy_id) REFERENCES public.resource_server_policy(id);


--
-- Name: identity_provider_config fkdc4897cf864c4e43; Type: FK CONSTRAINT; Schema: public; Owner: keycloak
--

ALTER TABLE ONLY public.identity_provider_config
    ADD CONSTRAINT fkdc4897cf864c4e43 FOREIGN KEY (identity_provider_id) REFERENCES public.identity_provider(internal_id);


--
-- PostgreSQL database dump complete
--

\unrestrict oRaWO6J4LN91ZnPjGBzRkSKN1JSTI9OBBylk6SgdpNctmdUOc0BtHNZOfEGfojD

