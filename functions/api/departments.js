export async function onRequestGet({ env }) {
  if (!env.DB) return Response.json({ error: "D1 binding DB is not configured." }, { status: 503 });
  const { results } = await env.DB.prepare(
    "SELECT code, name, hod, faculty, students, block, established FROM departments ORDER BY code"
  ).all();
  return Response.json(results);
}

export async function onRequestPost({ request, env }) {
  if (!env.DB) return Response.json({ error: "D1 binding DB is not configured." }, { status: 503 });
  let d;
  try { d = await request.json(); } catch { return Response.json({ error: "Invalid JSON body." }, { status: 400 }); }
  const required = ["code", "name", "hod", "block"];
  if (required.some(k => typeof d[k] !== "string" || !d[k].trim()) ||
      !Number.isInteger(Number(d.faculty)) || Number(d.faculty) < 0 ||
      !Number.isInteger(Number(d.students)) || Number(d.students) < 0 ||
      !Number.isInteger(Number(d.established)) || Number(d.established) < 1800 || Number(d.established) > 2100) {
    return Response.json({ error: "Please enter valid details in every field." }, { status: 400 });
  }
  const code = d.code.trim().toUpperCase();
  try {
    await env.DB.prepare(
      "INSERT INTO departments (code, name, hod, faculty, students, block, established) VALUES (?, ?, ?, ?, ?, ?, ?)"
    ).bind(code, d.name.trim(), d.hod.trim(), Number(d.faculty), Number(d.students), d.block.trim(), Number(d.established)).run();
    return Response.json({ success: true, code }, { status: 201 });
  } catch (e) {
    if (String(e).includes("UNIQUE")) return Response.json({ error: "A department with this code already exists." }, { status: 409 });
    return Response.json({ error: "Unable to save department." }, { status: 500 });
  }
}