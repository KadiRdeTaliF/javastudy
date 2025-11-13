package com.company;

public class Computer {
    class Processor {
        private boolean IsStart = false;

        public void start() {
            IsStart = true;
        }

        public void shutdown() {
            IsStart = false;
        }
    }
    class RAM {
        private boolean IsStart = false;

        public void start() {
            IsStart = true;
            System.out.println("IsStart = " + IsStart );
        }

        public void shutdown() {
            IsStart = false;
            System.out.println("IsStart = " + IsStart);
        }
    }

    Processor I7 = new Processor();
    RAM trasfer = new RAM();
}
