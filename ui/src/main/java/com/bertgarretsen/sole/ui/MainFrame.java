package com.bertgarretsen.sole.ui;

import jakarta.inject.Inject;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    @Inject
    public MainFrame() throws HeadlessException {
        super("Sole");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1080, 720);
        setLocationRelativeTo(null);
    }
}
