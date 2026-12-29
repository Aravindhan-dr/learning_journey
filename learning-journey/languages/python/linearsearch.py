def linear_search(numbers, target):
    for i in range(len(numbers)):
        if numbers[i] == target:
            return i 
    return -1  


nums = [14, 7, 25, 3, 19]
target = 25

index = linear_search(nums, target)

if index != -1:
    print(f"Found {target} at index {index}")
else:
    print(f"{target} not found")
