package com.monprojet.transferservice.queries.handlers;

import com.monprojet.transferservice.events.*;
import com.monprojet.transferservice.queries.entities.TransferView;
import com.monprojet.transferservice.queries.repository.TransferViewRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component
public class TransferEventHandler {

    private final TransferViewRepository repository;

    public TransferEventHandler(TransferViewRepository repository) {
        this.repository = repository;
    }

    @EventHandler
    public void on(TransferCreatedEvent evt) {
        repository.save(new TransferView(
                evt.transferId(), evt.beneficiaryId(), evt.sourceRib(),
                evt.amount(), evt.description(), evt.date(), evt.type(), evt.status()
        ));
    }

    @EventHandler
    public void on(TransferStatusUpdatedEvent evt) {
        repository.findById(evt.transferId()).ifPresent(view -> {
            view.setStatus(evt.newStatus());
            repository.save(view);
        });
    }
}
