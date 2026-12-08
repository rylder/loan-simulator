package br.com.techtalk.loansimulator.exception

class SimulationNotFoundException(id: Long) : BusinessException("Simulation $id not found")
