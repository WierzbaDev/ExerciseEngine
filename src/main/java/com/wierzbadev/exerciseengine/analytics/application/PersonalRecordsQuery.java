package com.wierzbadev.exerciseengine.analytics.application;

import java.util.List;

public interface PersonalRecordsQuery {
    List<PersonalRecords> getTodayPR(String keycloakId);
}
