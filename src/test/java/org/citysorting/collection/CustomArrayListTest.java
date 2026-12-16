package org.citysorting.collection;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CustomArrayListTest {
    @Test
    void newListIsEmpty() {
        assertEquals(0, new CustomArrayList<String>().size());
    }

    @Test
    void listGrowsWithoutLosingElements() {
        CustomArrayList<Integer> list = new CustomArrayList<>();
        for (int i = 0; i < 100; i++) {
            list.add(i);
        }
        assertEquals(100, list.size());
        for (int i = 0; i < 100; i++) {
            assertEquals(Integer.valueOf(i), list.get(i));
        }
    }

    @Test
    void setReturnsOldValue() {
        CustomArrayList<String> list = new CustomArrayList<>();
        list.add("old");
        assertEquals("old", list.set(0, "new"));
        assertEquals("new", list.get(0));
        assertEquals(1, list.size());
    }

    @Test
    void wrongIndexIsRejected() {
        CustomArrayList<String> list = new CustomArrayList<>();
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(0));
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.set(0, "A"));
    }
}

