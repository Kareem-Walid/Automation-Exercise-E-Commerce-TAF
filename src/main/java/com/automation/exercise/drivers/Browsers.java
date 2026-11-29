package com.automation.exercise.drivers;

public enum Browsers {


    CHROME {
        @Override
        public AbstractDriver createDriverFactory() {
            return new ChromeFactory();
        }
    },


    EDGE {
        @Override
        public AbstractDriver createDriverFactory() {
            return new EdgeFactory();
        }
    };



    public abstract AbstractDriver createDriverFactory();
}