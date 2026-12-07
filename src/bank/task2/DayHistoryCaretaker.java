package bank.task2;

import java.util.LinkedHashMap;
import java.util.Map;

public class DayHistoryCaretaker {
    private final Map<String, LedgerMemento> checkpoints = new LinkedHashMap<>();

    public void save(LedgerMemento memento) {
        checkpoints.put(memento.getCheckpointName(), memento);
    }

    public LedgerMemento get(String checkpointName) {
        LedgerMemento memento = checkpoints.get(checkpointName);
        if (memento == null) {
            throw new IllegalArgumentException("Контрольну точку не знайдено: " + checkpointName);
        }
        return memento;
    }
}