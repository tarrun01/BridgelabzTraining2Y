package com.gla.linkedlist;

public class TextEditorUndoRedo {
    private static final int LIMIT = 10;

    private static class State {
        String text;
        State next, prev;

        State(String text) {
            this.text = text;
        }
    }

    private State head = new State("");
    private State current = head;
    private int position = 1;

    private void edit(String text) {
        State state = new State(text);
        current.next = state;
        state.prev = current;
        current = state;
        position++;
        if (position > LIMIT) {
            State oldHead = head;
            head = head.next;
            head.prev = null;
            oldHead.next = null;
            position--;
        }
    }

    private boolean undo() {
        if (current.prev == null) return false;
        current = current.prev;
        position--;
        return true;
    }

    private boolean redo() {
        if (current.next == null) return false;
        current = current.next;
        position++;
        return true;
    }

    private void display() {
        System.out.println("Current text: " + current.text);
    }

    public static void main(String[] args) {
        TextEditorUndoRedo editor = new TextEditorUndoRedo();
        editor.edit("Hello");
        editor.edit("Hello world");
        editor.display();
        editor.undo();
        editor.display();
        editor.redo();
        editor.display();
        editor.undo();
        editor.edit("Hello Java");
        editor.display();
        System.out.println("Redo available: " + editor.redo());
    }
}
