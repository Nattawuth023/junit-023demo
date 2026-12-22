package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class RectangleTest {

    @Test
    public void testGetArea() {
        Rectangle rect = new Rectangle(5.0, 10.0);
        // ตรวจสอบว่าพื้นที่เท่ากับ 50.0 (กำหนดค่าคลาดเคลื่อนทศนิยม 0.0001)
        assertEquals(50.0, rect.getArea(), 0.0001);
    }

    @Test
    public void testSettersAndArea() {
        Rectangle rect = new Rectangle(2.0, 3.0);
        rect.setWidth(7.5);
        rect.setHeight(4.0);
       
        assertEquals(7.5, rect.getWidth(), 0.0001);
        assertEquals(4.0, rect.getHeight(), 0.0001);
        assertEquals(30.0, rect.getArea(), 0.0001);
    }
}