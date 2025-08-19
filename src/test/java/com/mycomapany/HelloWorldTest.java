package com.mycomapany;

import com.mycompany.HelloWorld;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.logging.Handler;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HelloWorldTest {

    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;
    private static final Logger logger = Logger.getLogger(HelloWorld.class.getName());
    private TestHandler testHandler;

    @BeforeEach
    void setUp() {
        System.setOut(new PrintStream(outContent));
        testHandler = new TestHandler();
        logger.addHandler(testHandler);
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
        logger.removeHandler(testHandler);
    }

    @Test
    void testMainPrintsHelloWorld() {
        HelloWorld.main(new String[]{});
        assertEquals("Hello, World!" + System.lineSeparator(), outContent.toString());
    }

    @Test
    void testMainLogsHelloWorld() {
        HelloWorld.main(new String[]{});
        assertTrue(testHandler.isMessageLogged("Hello, World!"));
    }

    // Custom handler to capture log records
    private static class TestHandler extends Handler {
        private boolean messageLogged = false;
        private String messageToFind = "";

        public boolean isMessageLogged(String message) {
            this.messageToFind = message;
            // This is a bit of a hack to check the log after the fact.
            // A better approach might be to use a list of captured messages.
            for (LogRecord record : getRecords()) {
                if (record.getMessage().equals(messageToFind)) {
                    messageLogged = true;
                    break;
                }
            }
            return messageLogged;
        }

        private java.util.List<LogRecord> records = new java.util.ArrayList<>();

        @Override
        public void publish(LogRecord record) {
            records.add(record);
        }

        public java.util.List<LogRecord> getRecords() {
            return records;
        }

        @Override
        public void flush() {
        }

        @Override
        public void close() throws SecurityException {
        }
    }
}
