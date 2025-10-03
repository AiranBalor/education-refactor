package edu.t1;

import java.lang.reflect.Field;
import java.util.*;

public class Res {
    
    public void reset(Object... objects) throws Exception {
        for (Object obj : objects) {
            resetObject(obj);
        }
    }
    
    // TODO Hash Map вместо цикла в цикле с циклом
    private void resetObject(Object obj) throws Exception {
        Class<?> currentClass = obj.getClass();
        List<Field> allFields = collectAllFields(currentClass);
        
        for (Field field : allFields) {
            if (shouldResetField(field)) {
                resetField(obj, field);
            }
        }
    }
    
    private List<Field> collectAllFields(Class<?> clazz) {
        List<Field> fields = new ArrayList<>();
        Class<?> currentClass = clazz;
        
        while (currentClass != null && currentClass != Object.class) {
            fields.addAll(Arrays.asList(currentClass.getDeclaredFields()));
            currentClass = currentClass.getSuperclass();
        }
        
        return fields;
    }
    
    private boolean shouldResetField(Field field) {
        return field.isAnnotationPresent(Default.class);
    }
    
    private void resetField(Object target, Field field) throws Exception {
        Default defaultAnnotation = field.getAnnotation(Default.class);
        Class<?> defaultValueClass = defaultAnnotation.value();
        Field matchingField = findMatchingField(field.getType(), defaultValueClass);
        
        if (matchingField != null) {
            setFieldValue(target, field, matchingField, defaultValueClass);
        }
    }
    
    private Field findMatchingField(Class<?> targetType, Class<?> sourceClass) {
        for (Field sourceField : sourceClass.getDeclaredFields()) {
            if (targetType.equals(sourceField.getType())) {
                return sourceField;
            }
        }
        return null;
    }
    
    private void setFieldValue(Object target, Field targetField, Field sourceField, 
                             Class<?> sourceClass) throws Exception {
        targetField.setAccessible(true);
        sourceField.setAccessible(true);
        
        Object defaultValueInstance = sourceClass.getDeclaredConstructor().newInstance();
        Object value = sourceField.get(defaultValueInstance);
        
        targetField.set(target, value);
    }
}