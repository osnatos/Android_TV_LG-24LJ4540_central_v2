
package com.example.android_lg_tv;

import org.junit.Test;

import static org.junit.Assert.*;

public class ButtonEventQueueTest {

    @Test
    public void rejectsEleventhPressWhenQueueIsFull()
            throws InterruptedException {

        ButtonEventQueue queue = new ButtonEventQueue();

        // Заполняем FIFO десятью событиями
        for (int i = 0; i < 10; i++) {
            assertTrue(queue.putEvent(
                    ButtonEventQueue.TYPE_PRESS,
                    (byte) 0x02,
                    i
            ));
        }

        // Одиннадцатое событие должно быть отклонено
        assertFalse(queue.putEvent(
                ButtonEventQueue.TYPE_PRESS,
                (byte) 0x02,
                10
        ));

        // Проверяем, что все десять событий сохранились
        for (int i = 0; i < 10; i++) {
            ButtonEventQueue.VolumeEvent event = queue.takeEvent();

            assertEquals(ButtonEventQueue.TYPE_PRESS, event.type);
            assertEquals((byte) 0x02, event.cmdCode);
            assertEquals((long) i, event.timeMs);
        }
    }
}
