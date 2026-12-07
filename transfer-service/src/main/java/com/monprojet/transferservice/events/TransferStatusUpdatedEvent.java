package com.monprojet.transferservice.events;

public record TransferStatusUpdatedEvent(String transferId, String newStatus) {}
