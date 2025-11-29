package com.esdevelopment.hubcore.util;

import lombok.experimental.UtilityClass;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

@UtilityClass
public class ReflectionUtil {

    public Field accessField(Class<?> object, String name) {
        try {

            Field field = object.getDeclaredField(name);
            field.setAccessible(true);
            return field;

        } catch (NoSuchFieldException e) {
            e.printStackTrace();
            return null;
        }
    }

    public Method accessMethod(Class<?> object, String name, boolean printStackTrace, Class<?>... params) {
        try {

            Method method = object.getMethod(name, params);
            method.setAccessible(true);
            return method;

        } catch (NoSuchMethodException e) {
            if (printStackTrace)
                e.printStackTrace();
            return null;
        }
    }

    public Method accessMethod(Class<?> object, String name, Class<?>... params) {
        return accessMethod(object, name, true, params);
    }

    public Constructor<?> accessConstructor(Class<?> object, int index) {
        Constructor<?> constructor = object.getDeclaredConstructors()[index];
        constructor.setAccessible(true);
        return constructor;
    }

    public <T> Constructor<T> accessConstructor(Class<T> object, Class<?>... args) {
        try {

            Constructor<?> constructor = object.getConstructor(args);
            constructor.setAccessible(true);
            return (Constructor<T>) constructor;

        } catch (NoSuchMethodException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void set(Field field, Object object, Object value) {
        try {

            field.set(object, value);

        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    public Class<?> getClass(String name) {
        try {

            return Class.forName(name);

        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public <T> T fetch(Field field, Object instance) {
        try {

            return (T) field.get(instance);

        } catch (IllegalAccessException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public <T> T fetch(Method method, Object instance, Object... args) {
        try {

            return (T) method.invoke(instance, args);

        } catch (IllegalAccessException e) {
            throw new IllegalArgumentException(e);

        } catch (InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean doesClassExist(String name) {
        try {
            Class.forName(name);
            return true;
        } catch (ClassNotFoundException e) {
            return false;
        }
    }

}