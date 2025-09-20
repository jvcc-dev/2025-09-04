// Originator
class Editor {
    private String content;

    public void setContent(String content) {
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    public Memento createMemento() {
        return new Memento(content);
    }

    public void restore(Memento memento) {
        this.content = memento.getSavedContent();
    }

    // Classe interna Memento
    public static class Memento {
        private final String savedContent;

        private Memento(String content) {
            this.savedContent = content;
        }

        private String getSavedContent() {
            return savedContent;
        }
    }
}

// Caretaker
class History {
    private final java.util.Stack<Editor.Memento> states = new java.util.Stack<>();

    public void save(Editor editor) {
        states.push(editor.createMemento());
    }

    public void undo(Editor editor) {
        if (!states.isEmpty()) {
            editor.restore(states.pop());
        }
    }
}

// Uso
public class Main {
    public static void main(String[] args) {
        Editor editor = new Editor();
        History history = new History();

        editor.setContent("Versão 1");
        history.save(editor);

        editor.setContent("Versão 2");
        history.save(editor);

        editor.setContent("Versão 3");
        System.out.println("Atual: " + editor.getContent());

        history.undo(editor);
        System.out.println("Depois do undo: " + editor.getContent());
    }
}



Saída:

Atual: Versão 3
Depois do undo: Versão 2