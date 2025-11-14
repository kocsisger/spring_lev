package hu.inf.unideb.levspringdatafx2.backend;

import hu.inf.unideb.levspringdatafx2.frontend.BackendManager;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ConfigurableApplicationContext;

public class SpringBackendManager implements BackendManager {
    private ConfigurableApplicationContext ctx;

    @Override
    public void start() {
        ctx = SpringApplication.run(LevSpringDataFx2Application.class);
    }

    @Override
    public void stop() {
        ctx.close();
    }

    @Override
    public void print() {
        ((LevSpringDataFx2Application)ctx.getBean
                (LevSpringDataFx2Application.class)).printAll();
    }
}
