package org.example.skiingsimulator;

import org.jline.terminal.Terminal;
import org.jline.terminal.TerminalBuilder;
import org.jline.terminal.Attributes;

import java.io.IOException;

public class KeyboardEnter implements AutoCloseable {
    private final Terminal terminal;
    private final Attributes originalAttributes;

    public KeyboardEnter() throws IOException {
        terminal = TerminalBuilder.builder()
                .system(true)
                .build();

        originalAttributes = terminal.enterRawMode();
    }

    // reading inputs every 100 msc
    public int readKey() throws IOException {
        return terminal.reader().read(1000);
    }

    @Override
    // closing terminal
    public void close() throws IOException {
        terminal.setAttributes(originalAttributes);
        terminal.close();
    }
}

