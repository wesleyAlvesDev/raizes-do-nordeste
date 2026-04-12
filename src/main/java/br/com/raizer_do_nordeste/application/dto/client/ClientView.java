package br.com.raizer_do_nordeste.application.dto.client;

public interface ClientView {
    String getId();
    String getName();
    String getCpf();
    String getEmail();
    String getPhone();
    String getStreet();
    String getNumber();
    String getComplement();
    String getNeighborhood();
    String getCity();
    String getState();
    String getZipCode();
    Boolean getAcceptLgpd();
    Boolean getAcceptMarketing();
}
