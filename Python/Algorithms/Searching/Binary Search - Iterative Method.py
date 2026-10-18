N, Key = map(int, input().split())
Array = list(map(int, input().split()))[:N]
def binary_search(Array, Key):
    Low, High = 0, len(Array) - 1
    while Low <= High:
        Mid = (Low + High) // 2
        if Array[Mid] == Key:
            return Mid
        elif Array[Mid] > Key:
            High = Mid - 1
        else:
            Low = Mid + 1
    return -1
Result = binary_search(Array, Key)
if Result == -1:
    print(f"{Key} is not found in the Array.")
else:
    print(f"{Key} is found at index {Result}.")