package edu.t1;

import org.junit.jupiter.api.Test;
import java.util.Objects;
import static org.junit.jupiter.api.Assertions.*;

class ResTest {
    
    static class TestDefaults {
        public static final int DEFAULT_INT = 0;
        public static final boolean DEFAULT_BOOLEAN = false;
        public static final String DEFAULT_STRING = "default";
        public static final double DEFAULT_DOUBLE = 0.0;
    }
    
    static class TestEntity {
        @Default(TestDefaults.class)
        private int number;
        
        @Default(TestDefaults.class)
        private boolean flag;
        
        @Default(TestDefaults.class)
        private String text;
        
        @Default(TestDefaults.class)
        private double value;
        
        public TestEntity() {}
        
        public TestEntity(int number, boolean flag, String text, double value) {
            this.number = number;
            this.flag = flag;
            this.text = text;
            this.value = value;
        }
        
        public int getNumber() { return number; }
        public boolean isFlag() { return flag; }
        public String getText() { return text; }
        public double getValue() { return value; }
        
        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            TestEntity that = (TestEntity) o;
            return number == that.number && 
                   flag == that.flag && 
                   Double.compare(that.value, value) == 0 && 
                   Objects.equals(text, that.text);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(number, flag, text, value);
        }
        
        @Override
        public String toString() {
            return String.format(
                "TestEntity{number=%d, flag=%s, text='%s', value=%.2f}",
                number, flag, text, value
            );
        }
    }
    
    @Test
    void testResetToDefaultValues() throws Exception {
        Res res = new Res();
        TestEntity entity = new TestEntity(42, true, "custom text", 3.14);
        
        res.reset(entity);

        assertEquals(TestDefaults.DEFAULT_INT, entity.getNumber());
        assertEquals(TestDefaults.DEFAULT_BOOLEAN, entity.isFlag());
        assertEquals(TestDefaults.DEFAULT_STRING, entity.getText());
        assertEquals(TestDefaults.DEFAULT_DOUBLE, entity.getValue(), 0.001);
    }
    
    @Test
    void testResetMultipleObjects() throws Exception {
        Res res = new Res();
        TestEntity entity1 = new TestEntity(1, true, "text1", 1.0);
        TestEntity entity2 = new TestEntity(2, false, "text2", 2.0);
        
        res.reset(entity1, entity2);
        
        assertEquals(TestDefaults.DEFAULT_INT, entity1.getNumber());
        assertEquals(TestDefaults.DEFAULT_INT, entity2.getNumber());
    }
}