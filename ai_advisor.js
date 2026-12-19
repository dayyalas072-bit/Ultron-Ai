// Sky-Drive AI Advisor: deterministic, offline telemetry analysis.
// This supplements the research simulation; it does not replace CARLA, HAIM-DRL, or VLM-RL.
function num(v) { const n = Number(v); return Number.isFinite(n) ? n : null; }
function analyzeTelemetry(data = {}) {
  const speed = num(data.speed ?? data.velocity ?? data.vehicle_speed);
  const collision = Boolean(data.collision || data.has_collision || data.safety_violation);
  const ttc = num(data.ttc ?? data.time_to_collision);
  const lane = data.lane_invasion || data.off_lane;
  const warnings = [];
  if (collision) warnings.push('Collision or safety-violation flag detected. Stop the scenario and inspect the replay.');
  if (ttc !== null && ttc > 0 && ttc < 2) warnings.push('Critical time-to-collision (<2 s). Recommend braking/avoidance and scenario review.');
  else if (ttc !== null && ttc >= 2 && ttc < 4) warnings.push('Low time-to-collision (<4 s). Increase following distance and review agent interaction.');
  if (lane) warnings.push('Lane departure/invasion indicator detected. Review lane keeping and VRU interaction.');
  if (speed !== null && speed < 0) warnings.push('Negative speed value received; check telemetry units/sign convention.');
  if (!warnings.length) warnings.push('No configured safety trigger detected in the received fields. This is not a guarantee of safety.');
  return { source:'Sky-Drive AI Advisor (offline rules)', timestamp:new Date().toISOString(), metrics:{speed,ttc}, warnings,
    summary: collision ? 'Safety event detected.' : (warnings.length > 1 || warnings[0].startsWith('Critical') ? 'Potentially unsafe interaction needs review.' : 'No configured critical event detected.'),
    disclaimer:'Rule-based assistance only; not a certified autonomous-driving controller. Do not use to control real vehicles.' };
}
function chatReply(message, telemetry) {
  const q=String(message||'').toLowerCase();
  if (/help|commands|what can you do/.test(q)) return 'I can summarize the latest Sky-Drive telemetry, flag configured safety indicators (collision, TTC, lane departure), and explain that a simulation review is needed. Ask: analyze, status, collision, ttc, or speed.';
  if (/analy[sz]|safety|risk|collision|ttc|lane|status|speed/.test(q)) {
    const a=analyzeTelemetry(telemetry||{});
    return a.summary+' '+a.warnings.join(' ');
  }
  if (/hello|hi|namaste/.test(q)) return 'Hello. Sky-Drive AI Advisor is online locally with the Sky-Drive server. I can analyze telemetry and safety indicators.';
  return 'I am the offline Sky-Drive rule-based advisor. I do not contain a generative language model. Ask me to analyze telemetry, check safety, or type help.';
}
module.exports={analyzeTelemetry,chatReply};
