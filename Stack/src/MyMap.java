
    public class MyMap<K, V> {

        private Object[] keys;
        private Object[] values;
        private int count;

        public MyMap() {
            keys = new Object[10];
            values = new Object[10];
            count = 0;
        }

        private boolean areEqual(Object first, Object second) {
            if (first == second) {
                return true;
            }

            if (first == null || second == null) {
                return false;
            }

            return first.equals(second);
        }

        private int findKeyIndex(Object key) {
            for (int index = 0; index < count; index++) {
                if (areEqual(keys[index], key)) {
                    return index;
                }
            }

            return -1;
        }

        private void increaseCapacity() {
            Object[] newKeys = new Object[keys.length * 2];
            Object[] newValues = new Object[values.length * 2];

            for (int index = 0; index < count; index++) {
                newKeys[index] = keys[index];
                newValues[index] = values[index];
            }

            keys = newKeys;
            values = newValues;
        }

        public int size() {
            return count;
        }

        public boolean isEmpty() {
            return count == 0;
        }

        public boolean containsKey(Object key) {
            return findKeyIndex(key) != -1;
        }

        public boolean containsValue(Object value) {
            for (int index = 0; index < count; index++) {
                if (areEqual(values[index], value)) {
                    return true;
                }
            }

            return false;
        }

        public V get(Object key) {
            int index = findKeyIndex(key);

            if (index == -1) {
                return null;
            }

            V value = (V) values[index];
            return value;
        }

        public V put(K key, V value) {
            int index = findKeyIndex(key);

            if (index != -1) {
                V oldValue = (V) values[index];
                values[index] = value;

                return oldValue;
            }

            if (count == keys.length) {
                increaseCapacity();
            }

            keys[count] = key;
            values[count] = value;
            count++;

            return null;
        }


        public void clear() {


        }
    }
