package com.bertgarretsen.sole.app;

import com.bertgarretsen.sole.core.CoreModule;
import com.bertgarretsen.sole.pdf.PdfModule;
import com.bertgarretsen.sole.ui.MainFrame;
import com.bertgarretsen.sole.ui.UiModule;
import com.formdev.flatlaf.FlatDarkLaf;
import com.google.inject.Guice;
import com.google.inject.Injector;

import javax.swing.*;

public class Main {

    static void main() {
        FlatDarkLaf.setup();

        Injector injector = Guice.createInjector(
                new CoreModule(),
                new PdfModule(),
                new UiModule()
        );

        SwingUtilities.invokeLater(() -> {
            MainFrame frame = injector.getInstance(MainFrame.class);
            frame.setVisible(true);
        });
    }

}
