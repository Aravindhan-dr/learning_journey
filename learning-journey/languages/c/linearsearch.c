#include <stdio.h>
int LinearSearch(int arr[], int size, int target);
int main() {
    int arr[] = {1, 3, 4, 5, 6, 7, 8, 10};
    int size = sizeof(arr) / sizeof(arr[0]);
    int target = 8;
    int index = LinearSearch(arr, size, target);
    if (index != -1) {
        printf("Element found at the index: %d\n", index);
    } else {
        printf("Element not found\n");
    }

    return 0;
}
int LinearSearch(int arr[], int size, int target) {
    for (int i = 0; i < size; i++) {
        if (arr[i] == target) {
            return i;
        }
    }
    return -1;
}