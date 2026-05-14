package M2.PanthyDev.batbuddybackend.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "battery_data")
public class BatteryRow {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer currentMAh;
    private Integer powerSavingOn;
    private String timestamp;
    private Integer maxCapacityMAh;
    private Integer estimatedBatTimeLeft;
    private Integer percentLeft;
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