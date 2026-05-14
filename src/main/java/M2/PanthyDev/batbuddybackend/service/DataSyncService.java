package M2.PanthyDev.batbuddybackend.service;

import M2.PanthyDev.batbuddybackend.dto.BatBuddyPayload;
import M2.PanthyDev.batbuddybackend.model.AppRow;
import M2.PanthyDev.batbuddybackend.model.BatteryRow;
import M2.PanthyDev.batbuddybackend.repository.AppRepository;
import M2.PanthyDev.batbuddybackend.repository.BatteryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DataSyncService {

    private final BatteryRepository batteryRepository;
    private final AppRepository appRepository;

    public DataSyncService(BatteryRepository batteryRepository, AppRepository appRepository) {
        this.batteryRepository = batteryRepository;
        this.appRepository = appRepository;
    }

    @Transactional
    public void syncData(BatBuddyPayload payload) {
        BatBuddyPayload.Metadata metadata = payload.getMetadata();

        if (payload.getBatteryRows() != null) {
            List<BatteryRow> batteryEntities = payload.getBatteryRows().stream()
                    .map(dto -> mapToBatteryEntity(dto, metadata))
                    .collect(Collectors.toList());
            batteryRepository.saveAll(batteryEntities);
        }

        if (payload.getAppRows() != null) {
            List<AppRow> appEntities = payload.getAppRows().stream()
                    .map(dto -> mapToAppEntity(dto, metadata))
                    .collect(Collectors.toList());
            appRepository.saveAll(appEntities);
        }
    }

    private BatteryRow mapToBatteryEntity(BatBuddyPayload.BatteryRowDTO dto, BatBuddyPayload.Metadata metadata) {
        BatteryRow entity = new BatteryRow();
        entity.setCurrentMAh(dto.getCurrentMAh());
        entity.setPowerSavingOn(dto.getPowerSavingOn());
        entity.setTimestamp(dto.getTimestamp());
        entity.setMaxCapacityMAh(dto.getMaxCapacityMAh());
        entity.setEstimatedBatTimeLeft(dto.getEstimatedBatTimeLeft());
        entity.setPercentLeft(dto.getPercentLeft());
        entity.setSyncBatchId(dto.getSyncBatchId());
        entity.setSenderId(dto.getSenderId());
        entity.setDeviceLabel(dto.getDeviceLabel());
        entity.setUploadedAt(dto.getUploadedAt());
        entity.setSyncMode(dto.getSyncMode());
        entity.setSourceTable(dto.getSourceTable());

        // Map missing fields from metadata if they are not in the row
        if (metadata != null) {
            entity.setDeviceManufacturer(metadata.getDeviceManufacturer());
            entity.setDeviceModel(metadata.getDeviceModel());
            entity.setAndroidVersion(metadata.getAndroidVersion());
            entity.setSdkInt(metadata.getSdkInt());
            entity.setPackageName(metadata.getPackageName());
        }

        return entity;
    }

    private AppRow mapToAppEntity(BatBuddyPayload.AppRowDTO dto, BatBuddyPayload.Metadata metadata) {
        AppRow entity = new AppRow();
        entity.setAppName(dto.getAppName());
        entity.setTimestamp(dto.getTimestamp());
        entity.setAppCategory(dto.getAppCategory());
        entity.setAppDischarge(dto.getAppDischarge());
        entity.setBackgroundProcessCount(dto.getBackgroundProcessCount());
        entity.setSyncBatchId(dto.getSyncBatchId());
        entity.setSenderId(dto.getSenderId());
        entity.setDeviceLabel(dto.getDeviceLabel());
        entity.setUploadedAt(dto.getUploadedAt());
        entity.setSyncMode(dto.getSyncMode());
        entity.setSourceTable(dto.getSourceTable());

        // Map missing fields from metadata if they are not in the row
        if (metadata != null) {
            entity.setDeviceManufacturer(metadata.getDeviceManufacturer());
            entity.setDeviceModel(metadata.getDeviceModel());
            entity.setAndroidVersion(metadata.getAndroidVersion());
            entity.setSdkInt(metadata.getSdkInt());
            entity.setPackageName(metadata.getPackageName());
        }

        return entity;
    }
}