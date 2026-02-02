package com.ledgerfx;

import com.ledgerfx.config.CustomSplashScreen;
import com.ledgerfx.views.LoginView;
import de.felixroske.jfxsupport.AbstractJavaFxApplicationSupport;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Collection;
import java.util.Collections;
import java.util.Objects;

@SpringBootApplication
public class LedgerFxApplication extends AbstractJavaFxApplicationSupport {

    public static void main(String[] args) {
        launch(LedgerFxApplication.class, LoginView.class, new CustomSplashScreen(), args);
    }

    @Override
    public void init() throws Exception {
        super.init();
    }

}

