CREATE UNIQUE INDEX ux_one_active_session_per_user
    ON workout_sessions (keycloak_id)
    WHERE status = 'ACTIVE';