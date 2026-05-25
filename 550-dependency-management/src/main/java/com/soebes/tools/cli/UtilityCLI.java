package com.soebes.tools.cli;

import java.util.Calendar;
import java.util.Date;
import org.apache.log4j.Logger;
import com.soebes.tools.DateDifferenceExample.Dates;

public class UtilityCLI {

    private static Logger LOGGER = Logger.getLogger(UtilityCLI.class);

    public static void main(String[] args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UtilityCLI(String[] args) {
        UtilityCommands commands = new UtilityCommands(args);
        if (commands.getMainCommand().isHelp()) {
            commands.getCommander().usage();
            System.exit(0);
        }
        if (commands.isDiffCommand()) {
            runDiff(commands.getDiffCommand());
        }
    }

    public void runDiff(DiffCommand diffCommand) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
