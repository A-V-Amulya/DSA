N, Key = map(int, input().split())
Array = list(map(int, input().split()))[:N]
def binary_search(Array, Key, Low, High):
    if Low <= High:
        Mid = (Low + High) // 2
        if Array[Mid] == Key:
            return Mid
        elif Array[Mid] > Key:
            return binary_search(Array, Key, Low, Mid - 1)  
        else:
            return binary_search(Array, Key, Mid + 1, High)   
    return -1
Result = binary_search(Array, Key, 0, len(Array) - 1)
if Result == -1:
    print(f"{Key} is not found in the Array.")
else:
    print(f"{Key} is found at index {Result}.")