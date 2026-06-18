package br.com.designpattern.proxy.decorator;

import br.com.designpattern.proxy.service.ConfigurationDummyService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Slf4j
@Primary
@Component
public class DummyServiceDecorator extends ConfigurationDummyService {

    @Override
    public void logDelegateId() {
        log.info("[DummyServiceDecorator] Decorando logDelegateId() com ID: {}", this.getServiceId());
        super.logDelegateId();
    }

    @Override
    public String simulateBehaviour() {
        var message = "Simulando comportamento do serviço decorado com ID: " + this.getServiceId();
        log.info(message);
        return message;
    }



}
