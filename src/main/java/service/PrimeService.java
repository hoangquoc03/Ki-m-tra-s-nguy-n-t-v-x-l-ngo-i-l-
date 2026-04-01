package service;

public class PrimeService {
    public boolean isPrime(int n) {
        if (n < 2) return false;

        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public void validate(int n) throws Exception {
        if (n <= 0) {
            throw new Exception("Số không hợp lệ! Phải > 0");
        }
    }
}
