package br.com.techtalk.loansimulator.exception

import java.math.BigDecimal

class AmountAboveLimitException(limit: BigDecimal) : BusinessException("Amount above the R$ $limit limit")
