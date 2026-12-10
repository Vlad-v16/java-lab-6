package io;

public interface LineParser<T> {
    T parse(String line);
}