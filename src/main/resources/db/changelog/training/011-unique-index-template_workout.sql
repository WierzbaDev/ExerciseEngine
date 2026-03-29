ALTER TABLE template_workout_days
    ADD CONSTRAINT unique_day_per_template
        UNIQUE (plan_template_id, day_index);