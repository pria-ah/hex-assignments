public boolean validateRefund(Payment payment) {
    if (!"SUCCESS".equals(payment.getStatus())) {
        throw new IllegalArgumentException("Refund allowed only for successful payments");
    }

    if (refundAmount <= 0) {
        throw new IllegalArgumentException("Refund amount must be greater than zero");
    }

    if (refundAmount > payment.getAmount()) {
        throw new IllegalArgumentException("Refund cannot exceed payment amount");
    }

    return true;
}