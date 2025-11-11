package org.project.msachat.services;

import org.project.msachat.entities.Achat;

import java.util.List;

public interface AchatService {
    Achat saveAchat(Achat achat);
    List<Achat> getAllAchats();
    Achat getAchat(Long id);
}
