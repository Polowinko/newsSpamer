package org.polowinko.newsspamer.model;

public class MorningBriefingResult {

    public MorningBriefingResult(String summaryText, String sourceModel) {
        this.summaryText = summaryText;
        this.sourceModel = sourceModel;
    }

    public String getSummaryText() {
        return summaryText;
    }

    public String getSourceModel() {
        return sourceModel;
    }

    private final String summaryText;
    private final String sourceModel;
}
