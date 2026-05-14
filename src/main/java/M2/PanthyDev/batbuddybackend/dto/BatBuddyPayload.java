package M2.PanthyDev.batbuddybackend.dto;

import java.util.List;

public class BatBuddyPayload {
    private Metadata metadata;
    private List<BatteryRowDTO> batteryRows;
    private List<AppRowDTO> appRows;

    // Getters and Setters
    public Metadata getMetadata() { return metadata; }
    public void setMetadata(Metadata metadata) { this.metadata = metadata; }
    public List<BatteryRowDTO> getBatteryRows() { return batteryRows; }
    public void setBatteryRows(List<BatteryRowDTO> batteryRows) { this.batteryRows = batteryRows; }
    public List<AppRowDTO> getAppRows() { return appRows; }
    public void setAppRows(List<AppRowDTO> appRows) { this.appRows = appRows; }

    public static class Metadata {
        private String batchId;
        private String senderId;
        private String deviceManufacturer;
        private String deviceModel;
        private String deviceLabel;
        private String packageName;
        private String androidVersion;
        private Integer sdkInt;
        private String uploadedAt;
        private String syncMode;
        private String sourceDatabase;

        // Getters and Setters
        public String getBatchId() { return batchId; }
        public void setBatchId(String batchId) { this.batchId = batchId; }
        public String getSenderId() { return senderId; }
        public void setSenderId(String senderId) { this.senderId = senderId; }
        public String getDeviceManufacturer() { return deviceManufacturer; }
        public void setDeviceManufacturer(String deviceManufacturer) { this.deviceManufacturer = deviceManufacturer; }
        public String getDeviceModel() { return deviceModel; }
        public void setDeviceModel(String deviceModel) { this.deviceModel = deviceModel; }
        public String getDeviceLabel() { return deviceLabel; }
        public void setDeviceLabel(String deviceLabel) { this.deviceLabel = deviceLabel; }
        public String getPackageName() { return packageName; }
        public void setPackageName(String packageName) { this.packageName = packageName; }
        public String getAndroidVersion() { return androidVersion; }
        public void setAndroidVersion(String androidVersion) { this.androidVersion = androidVersion; }
        public Integer getSdkInt() { return sdkInt; }
        public void setSdkInt(Integer sdkInt) { this.sdkInt = sdkInt; }
        public String getUploadedAt() { return uploadedAt; }
        public void setUploadedAt(String uploadedAt) { this.uploadedAt = uploadedAt; }
        public String getSyncMode() { return syncMode; }
        public void setSyncMode(String syncMode) { this.syncMode = syncMode; }
        public String getSourceDatabase() { return sourceDatabase; }
        public void setSourceDatabase(String sourceDatabase) { this.sourceDatabase = sourceDatabase; }
    }

    public static class BatteryRowDTO {
        private Integer currentMAh;
        private Integer powerSavingOn;
        private String timestamp;
        private Integer maxCapacityMAh;
        private Integer estimatedBatTimeLeft;
        private Integer percentLeft;
        private String syncBatchId;
        private String senderId;
        private String deviceLabel;
        private String uploadedAt;
        private String syncMode;
        private String sourceTable;

        // Getters and Setters
        public Integer getCurrentMAh() { return currentMAh; }
        public void setCurrentMAh(Integer currentMAh) { this.currentMAh = currentMAh; }
        public Integer getPowerSavingOn() { return powerSavingOn; }
        public void setPowerSavingOn(Integer powerSavingOn) { this.powerSavingOn = powerSavingOn; }
        public String getTimestamp() { return timestamp; }
        public void setTimestamp(String timestamp) { this.timestamp = timestamp; }
        public Integer getMaxCapacityMAh() { return maxCapacityMAh; }
        public void setMaxCapacityMAh(Integer maxCapacityMAh) { this.maxCapacityMAh = maxCapacityMAh; }
        public Integer getEstimatedBatTimeLeft() { return estimatedBatTimeLeft; }
        public void setEstimatedBatTimeLeft(Integer estimatedBatTimeLeft) { this.estimatedBatTimeLeft = estimatedBatTimeLeft; }
        public Integer getPercentLeft() { return percentLeft; }
        public void setPercentLeft(Integer percentLeft) { this.percentLeft = percentLeft; }
        public String getSyncBatchId() { return syncBatchId; }
        public void setSyncBatchId(String syncBatchId) { this.syncBatchId = syncBatchId; }
        public String getSenderId() { return senderId; }
        public void setSenderId(String senderId) { this.senderId = senderId; }
        public String getDeviceLabel() { return deviceLabel; }
        public void setDeviceLabel(String deviceLabel) { this.deviceLabel = deviceLabel; }
        public String getUploadedAt() { return uploadedAt; }
        public void setUploadedAt(String uploadedAt) { this.uploadedAt = uploadedAt; }
        public String getSyncMode() { return syncMode; }
        public void setSyncMode(String syncMode) { this.syncMode = syncMode; }
        public String getSourceTable() { return sourceTable; }
        public void setSourceTable(String sourceTable) { this.sourceTable = sourceTable; }
    }

    public static class AppRowDTO {
        private String appName;
        private String timestamp;
        private Integer appCategory;
        private Integer appDischarge;
        private Integer backgroundProcessCount;
        private String syncBatchId;
        private String senderId;
        private String deviceLabel;
        private String uploadedAt;
        private String syncMode;
        private String sourceTable;

        // Getters and Setters
        public String getAppName() { return appName; }
        public void setAppName(String appName) { this.appName = appName; }
        public String getTimestamp() { return timestamp; }
        public void setTimestamp(String timestamp) { this.timestamp = timestamp; }
        public Integer getAppCategory() { return appCategory; }
        public void setAppCategory(Integer appCategory) { this.appCategory = appCategory; }
        public Integer getAppDischarge() { return appDischarge; }
        public void setAppDischarge(Integer appDischarge) { this.appDischarge = appDischarge; }
        public Integer getBackgroundProcessCount() { return backgroundProcessCount; }
        public void setBackgroundProcessCount(Integer backgroundProcessCount) { this.backgroundProcessCount = backgroundProcessCount; }
        public String getSyncBatchId() { return syncBatchId; }
        public void setSyncBatchId(String syncBatchId) { this.syncBatchId = syncBatchId; }
        public String getSenderId() { return senderId; }
        public void setSenderId(String senderId) { this.senderId = senderId; }
        public String getDeviceLabel() { return deviceLabel; }
        public void setDeviceLabel(String deviceLabel) { this.deviceLabel = deviceLabel; }
        public String getUploadedAt() { return uploadedAt; }
        public void setUploadedAt(String uploadedAt) { this.uploadedAt = uploadedAt; }
        public String getSyncMode() { return syncMode; }
        public void setSyncMode(String syncMode) { this.syncMode = syncMode; }
        public String getSourceTable() { return sourceTable; }
        public void setSourceTable(String sourceTable) { this.sourceTable = sourceTable; }
    }
}