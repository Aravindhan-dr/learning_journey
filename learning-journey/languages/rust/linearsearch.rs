fn linear_search(numbers: &[i32], target: i32) -> Option<usize> {
    for i in 0..numbers.len() {
        if numbers[i] == target {
            return Some(i); // Found: return the index
        }
    }
    None // Not found
}

fn main() {
    let nums =; // Use square brackets [ ]
    let target = 25;

    match linear_search(&nums, target) {
        Some(index) => println!("Found {} at index {}", target, index),
        None => println!("{} not found", target),
    }
}
