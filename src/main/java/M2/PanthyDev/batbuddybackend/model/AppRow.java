package M2.PanthyDev.batbuddybackend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "app_data")
public class AppRow {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String appName;
    private String timestamp;
    private Integer appCategory;
    private Integer appDischarge;
    private Integer backgroundProcessCount;
    private String syncBatchId;
    private String senderId;
    private String deviceLabel;
    private String deviceManufacturer;
    private String deviceModel;
    private String androidVersion;
    private Integer sdkInt;
    private String packageName;
    private String uploadedAt;
    private String syncMode;
    private String sourceTable;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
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
    public String getDeviceManufacturer() { return deviceManufacturer; }
    public void setDeviceManufacturer(String deviceManufacturer) { this.deviceManufacturer = deviceManufacturer; }
    public String getDeviceModel() { return deviceModel; }
    public void setDeviceModel(String deviceModel) { this.deviceModel = deviceModel; }
    public String getAndroidVersion() { return androidVersion; }
    public void setAndroidVersion(String androidVersion) { this.androidVersion = androidVersion; }
    public Integer getSdkInt() { return sdkInt; }
    public void setSdkInt(Integer sdkInt) { this.sdkInt = sdkInt; }
    public String getPackageName() { return packageName; }
    public void setPackageName(String packageName) { this.packageName = packageName; }
    public String getUploadedAt() { return uploadedAt; }
    public void setUploadedAt(String uploadedAt) { this.uploadedAt = uploadedAt; }
    public String getSyncMode() { return syncMode; }
    public void setSyncMode(String syncMode) { this.syncMode = syncMode; }
    public String getSourceTable() { return sourceTable; }
    public void setSourceTable(String sourceTable) { this.sourceTable = sourceTable; }
}