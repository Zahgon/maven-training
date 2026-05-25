package com.soebes.tools.cli;

import com.beust.jcommander.JCommander;

public class UtilityCommands {

    public static final String PROGRAMM_NAME = "utilitiy";

    public static final String DIFF_COMMAND = "diff";

    private MainCommand mainCommand;

    private DiffCommand diffCommand;

    private JCommander commander;

    public UtilityCommands(String[] args) {
        mainCommand = new MainCommand();
        diffCommand = new DiffCommand();
        commander = new JCommander(mainCommand);
        getCommander().addCommand(DIFF_COMMAND, diffCommand);
        getCommander().setProgramName(PROGRAMM_NAME);
        getCommander().parse(args);
    }

    public boolean isDiffCommand() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JCommander getCommander() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MainCommand getMainCommand() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DiffCommand getDiffCommand() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
